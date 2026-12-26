package com.pereirajvdev.cit;

import com.pereirajvdev.PereiraCIT;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/** Reports real, same-priority CIT ambiguities once per resource reload. */
public final class CITConflictDiagnostics {
    private static final Set<String> REPORTED = ConcurrentHashMap.newKeySet();

    private CITConflictDiagnostics() {
    }

    public static void reportTie(CIT<?> selected, CIT<?> competing) {
        if (selected.weight != competing.weight) {
            return;
        }
        String first = selected.packName + ":" + selected.propertiesIdentifier;
        String second = competing.packName + ":" + competing.propertiesIdentifier;
        String key = first.compareTo(second) <= 0 ? first + "|" + second : second + "|" + first;
        if (REPORTED.add(key)) {
            PereiraCIT.logWarnLoading("Multiple CIT rules matched with equal weight " + selected.weight
                    + "; deterministic path priority selected " + first + " over " + second);
        }
    }

    public static void clear() {
        REPORTED.clear();
    }
}
