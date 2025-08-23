package ln3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import kn3.C40948g;

/* compiled from: UnavailableAnalyticsEventLogger.java */
/* renamed from: ln3.f */
/* loaded from: classes10.dex */
public class C44434f implements InterfaceC44429a {
    @Override // ln3.InterfaceC44429a
    public void logEvent(@NonNull String str, Bundle bundle) {
        C40948g.m122788f().m122790b("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
