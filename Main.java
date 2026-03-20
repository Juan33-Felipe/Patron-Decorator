import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;

public class Main {
    private static Suit hero = new IronMan();
    private static boolean fightTriggered = false;
    private static boolean win = false;

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        server.createContext("/", t -> {
            String q = t.getRequestURI().getQuery();
            
            if (q != null) {
                // Lógica de Equipamiento
                if (q.equals("a1")) hero = new Armor(hero, "Silver Centurion", 250);
                else if (q.equals("a2")) hero = new Armor(hero, "Hulkbuster", 600);
                else if (q.equals("w1")) hero = new Weapon(hero, "Laser Repulsor", 150);
                else if (q.equals("w2")) hero = new Weapon(hero, "Missile Pods", 250);
                // --- NUEVOS PODERES ---
                else if (q.equals("p1")) hero = new Power(hero, "Arc Reactor Pro", 300);
                else if (q.equals("p2")) hero = new Power(hero, "Nucleo de Vibranium", 500);
                // ----------------------
                else if (q.equals("b1")) hero = new Buff(hero, "JARVIS LINK", 1.3);
                else if (q.equals("b2")) hero = new Buff(hero, "OVERDRIVE", 1.6);
                else if (q.equals("reset")) {
                    hero = new IronMan();
                    fightTriggered = false;
                }
                else if (q.equals("fight")) {
                    fightTriggered = true;
                    win = (hero.getPower() > 1800);
                }
            }

            String html = "<html><head><style>"
                + "body { background: #0a0a0a; color: #00d4ff; font-family: 'Courier New', monospace; text-align: center; padding: 20px; }"
                + ".hud-main { border: 2px solid #00d4ff; background: rgba(0, 212, 255, 0.05); padding: 20px; border-radius: 15px; box-shadow: 0 0 20px #004a5c; margin-bottom: 20px; }"
                + ".power-val { font-size: 45px; color: #ff004c; text-shadow: 0 0 15px #ff004c; }"
                + ".fight-zone { display: flex; justify-content: center; align-items: center; height: 200px; border: 1px solid #333; margin: 20px 0; position: relative; overflow: hidden; background: #000; }"
                + ".fighter { width: 40px; height: 70px; position: absolute; border-radius: 5px; box-shadow: 0 0 15px currentColor; display: flex; align-items: center; justify-content: center; font-weight: bold; color: white; }"
                + "#ironman { background: #ed1c24; left: 20%; top: 30%; }"
                + "#thanos { background: #8e44ad; right: 20%; top: 30%; }"
                + "@keyframes clashHero { 0% { left: 20%; } 50% { left: 45%; } 100% { left: 20%; } }"
                + "@keyframes clashEnemy { 0% { right: 20%; } 50% { right: 45%; } 100% { right: 20%; } }"
                + "@keyframes death { 0% { opacity: 1; transform: scale(1); } 100% { opacity: 0; transform: scale(0) rotate(360deg); } }"
                + ".animate-hero { animation: clashHero 0.5s ease-in-out 3; }"
                + ".animate-enemy { animation: clashEnemy 0.5s ease-in-out 3; }"
                + ".animate-death { animation: death 1s ease-out forwards; animation-delay: 1.5s; }"
                + ".container { display: flex; justify-content: center; gap: 10px; flex-wrap: wrap; }"
                + ".category { border: 1px solid #333; padding: 10px; border-radius: 8px; width: 180px; background: #111; }"
                + ".btn { display: block; border: 1px solid #00d4ff; color: #00d4ff; padding: 8px; margin: 5px 0; text-decoration: none; transition: 0.3s; font-size: 11px; text-transform: uppercase; }"
                + ".btn:hover { background: #00d4ff; color: #000; box-shadow: 0 0 10px #00d4ff; }"
                + ".special-btn { background: #ed1c24; color: white; border: none; padding: 15px 30px; font-weight: bold; cursor: pointer; text-decoration: none; display: inline-block; margin: 10px; }"
                + "</style></head><body>"
                + "<h1>STARK INDUSTRIES - ARMORY HUD v5.0</h1>"
                + "<div class='hud-main'>"
                + "  <div class='power-val'>" + String.format("%.0f", hero.getPower()) + " MW</div>"
                + "  <p style='font-size: 12px;'><strong>SISTEMAS:</strong> " + hero.getDescription() + "</p>"
                + "</div>"
                + "<div class='fight-zone'>"
                + "  <div id='ironman' class='fighter'>IM</div>"
                + "  <div id='thanos' class='fighter'>TH</div>"
                + "  <h1 id='result' style='position:absolute; display:none; z-index:10; text-shadow: 0 0 10px black; font-size: 40px;'></h1>"
                + "</div>"
                + "<div class='container'>"
                + "  <div class='category'><h4>Armaduras</h4><a class='btn' href='?a1'>Silver Centurion</a><a class='btn' href='?a2'>Hulkbuster</a></div>"
                + "  <div class='category'><h4>Armas</h4><a class='btn' href='?w1'>Laser Repulsor</a><a class='btn' href='?w2'>Missile Pods</a></div>"
                + "  <div class='category'><h4>Poderes</h4><a class='btn' href='?p1'>Arc Reactor Pro</a><a class='btn' href='?p2'>Vibranium Core</a></div>"
                + "  <div class='category'><h4>Buffs</h4><a class='btn' href='?b1'>JARVIS LINK</a><a class='btn' href='?b2'>OVERDRIVE</a></div>"
                + "</div>"
                + "<div class='action-bar'>"
                + "  <a class='special-btn' href='?fight'>INICIAR COMBATE</a>"
                + "  <a class='btn' style='display:inline-block; border-color:gray; color:gray;' href='?reset'>REINICIAR</a>"
                + "</div>"
                + "<script>"
                + "  if (" + fightTriggered + ") {"
                + "    const ironman = document.getElementById('ironman');"
                + "    const thanos = document.getElementById('thanos');"
                + "    const result = document.getElementById('result');"
                + "    ironman.classList.add('animate-hero');"
                + "    thanos.classList.add('animate-enemy');"
                + "    setTimeout(() => {"
                + "      if (" + win + ") {"
                + "        thanos.classList.add('animate-death');"
                + "        result.innerText = 'VICTORIA'; result.style.color = 'lime';"
                + "      } else {"
                + "        ironman.classList.add('animate-death');"
                + "        result.innerText = 'DERROTA'; result.style.color = 'red';"
                + "      }"
                + "      result.style.display = 'block';"
                + "    }, 1500);"
                + "  }"
                + "</script></body></html>";

            t.sendResponseHeaders(200, html.length());
            OutputStream os = t.getResponseBody();
            os.write(html.getBytes());
            os.close();
        });

        server.start();
        System.out.println("HUD v5.0 iniciado en http://localhost:8080");
    }
}