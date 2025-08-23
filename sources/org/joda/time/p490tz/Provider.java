package org.joda.time.p490tz;

import java.util.Set;
import org.joda.time.DateTimeZone;

/* loaded from: classes11.dex */
public interface Provider {
    Set<String> getAvailableIDs();

    DateTimeZone getZone(String str);
}
