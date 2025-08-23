package net.danlew.android.joda;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.joda.time.DateTimeZone;
import p039b8.InterfaceC6142a;

/* loaded from: classes11.dex */
public class JodaTimeInitializer implements InterfaceC6142a<Object> {
    @Override // p039b8.InterfaceC6142a
    @NonNull
    public Object create(@NonNull Context context) throws ClassNotFoundException, SecurityException {
        try {
            DateTimeZone.setProvider(new C54992a(context));
            context.getApplicationContext().registerReceiver(new TimeZoneChangedReceiver(), new IntentFilter("android.intent.action.TIMEZONE_CHANGED"));
            return new Object();
        } catch (IOException e14) {
            throw new RuntimeException("Could not read ZoneInfoMap. You are probably using Proguard wrong.", e14);
        }
    }

    @Override // p039b8.InterfaceC6142a
    @NonNull
    public List<Class<? extends InterfaceC6142a<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }
}
