package yh3;

import ai3.C1025d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import di3.C22013a;
import ei3.C24869k;
import hi3.C32186f;
import ji3.C36682a;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import oi3.C57570l;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;
import yh3.C85482y;
import zh3.C87381b;

/* compiled from: AppEventsManager.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lyh3/y;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.y */
/* loaded from: classes7.dex */
public final class C85482y {

    /* renamed from: a */
    @NotNull
    public static final C85482y f352809a = new C85482y();

    @JvmStatic
    /* renamed from: a */
    public static final void m268621a() {
        if (C72602a.m228783d(C85482y.class)) {
            return;
        }
        try {
            C57583t c57583t = C57583t.f228915a;
            C57583t.m180036d(new a());
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85482y.class);
        }
    }

    /* compiled from: AppEventsManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"yh3/y$a", "Loi3/t$b;", "Loi3/p;", "fetchedAppSettings", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loi3/p;)V", "onError", "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: yh3.y$a */
    public static final class a implements C57583t.b {
        /* renamed from: h */
        public static final void m268628h(boolean z14) {
            if (z14) {
                C87381b.m274448b();
            }
        }

        /* renamed from: i */
        public static final void m268629i(boolean z14) {
            if (z14) {
                C36682a.m109606a();
            }
        }

        /* renamed from: j */
        public static final void m268630j(boolean z14) {
            if (z14) {
                C32186f.m95272f();
            }
        }

        /* renamed from: k */
        public static final void m268631k(boolean z14) {
            if (z14) {
                C22013a.m64592a();
            }
        }

        /* renamed from: l */
        public static final void m268632l(boolean z14) {
            if (z14) {
                C24869k.m73802a();
            }
        }

        /* renamed from: m */
        public static final void m268633m(boolean z14) {
            if (z14) {
                C1025d.m3338b();
            }
        }

        @Override // oi3.C57583t.b
        /* renamed from: a */
        public void mo180048a(C57578p fetchedAppSettings) {
            C57570l c57570l = C57570l.f228827a;
            C57570l.m179979a(C57570l.b.AAM, new C57570l.a() { // from class: yh3.s
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C85482y.a.m268628h(z14);
                }
            });
            C57570l.m179979a(C57570l.b.RestrictiveDataFiltering, new C57570l.a() { // from class: yh3.t
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C85482y.a.m268629i(z14);
                }
            });
            C57570l.m179979a(C57570l.b.PrivacyProtection, new C57570l.a() { // from class: yh3.u
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C85482y.a.m268630j(z14);
                }
            });
            C57570l.m179979a(C57570l.b.EventDeactivation, new C57570l.a() { // from class: yh3.v
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C85482y.a.m268631k(z14);
                }
            });
            C57570l.m179979a(C57570l.b.IapLogging, new C57570l.a() { // from class: yh3.w
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C85482y.a.m268632l(z14);
                }
            });
            C57570l.m179979a(C57570l.b.CloudBridge, new C57570l.a() { // from class: yh3.x
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C85482y.a.m268633m(z14);
                }
            });
        }

        @Override // oi3.C57583t.b
        public void onError() {
        }
    }
}
