package dev.pirogov.tigerkus;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * The content of the config file. Gson fills the fields by their names; a key that the file lacks keeps the value
 * given here.
 */
public class Settings {
    public Avoiding avoiding = new Avoiding();
    public Repulsion repulsion = new Repulsion();
    public Set<String> uuids = new LinkedHashSet<>();

    public static class Avoiding {
        public boolean enabled = true;
        public float maxDist = 8.0f;
        public double walkSpeedModifier = 1.2;
        public double sprintSpeedModifier = 1.4;
    }

    public static class Repulsion {
        public boolean enabled = true;
        public double strength = 2.0;
    }

    /** The file as text. Written by hand because Gson cannot write comments. */
    public String toJson5() {
        String uuidList = uuids.isEmpty() ? "[]" : "[\n\t\t\"" + String.join("\",\n\t\t\"", uuids) + "\"\n\t]";
        return """
                {
                	"avoiding": {
                		// If true, mobs will avoid players at all costs. Like creepers do with cats and ocelots.
                		"enabled": %s,
                		// Maximum distance at which mobs will avoid players.
                		"maxDist": %s,
                		// Walk speed modifier for far away mobs.
                		"walkSpeedModifier": %s,
                		// Sprint speed modifier for close mobs.
                		"sprintSpeedModifier": %s
                	},
                	"repulsion": {
                		// If true, player will repel any living entities that are trying to hurt Tiger (e.g. Slimes).
                		"enabled": %s,
                		// Repulsion strength.
                		"strength": %s
                	},
                	// UUIDs of Tigers who can bite!
                	"uuids": %s
                }
                """.formatted(avoiding.enabled, avoiding.maxDist, avoiding.walkSpeedModifier,
                avoiding.sprintSpeedModifier, repulsion.enabled, repulsion.strength, uuidList);
    }
}
