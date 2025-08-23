package p533qb;

import android.app.Application;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p510pb.C59822a;
import p570rb.InterfaceC63922a;
import xv3.AbstractC84087k0;

/* renamed from: qb.c */
/* loaded from: classes12.dex */
public final class C62173c extends Lambda implements Function0 {

    /* renamed from: d */
    public static final C62173c f247479d = new C62173c();

    public C62173c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Application application = AbstractC62174d.f247480a;
        if (application == null) {
            Intrinsics.m123828w("application");
            application = null;
        }
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new C59822a(applicationContext, (AbstractC84087k0) AbstractC62174d.f247481b.getValue(), (InterfaceC63922a) AbstractC62174d.f247482c.getValue());
    }
}
