package com.p063eg.shareduicomponents.identity.common;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import t82.AbstractC71892i;

/* compiled from: CompositionLocals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\u0003\u001a\u0004\b\t\u0010\u0005¨\u0006\u000b"}, m122960d2 = {"Ln0/u1;", "Lt82/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "e", "()Ln0/u1;", "LocalGoogleConfig", "Lt82/i$b;", "b", PhoneLaunchActivity.TAG, "LocalNaverConfig", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.identity.common.t0 */
/* loaded from: classes19.dex */
public final class C9308t0 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<AbstractC71892i.GoogleConfig> f45650a = C53482q.m167588d(null, new Function0() { // from class: com.eg.shareduicomponents.identity.common.r0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C9308t0.m36559c();
        }
    }, 1, null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<AbstractC71892i.NaverConfig> f45651b = C53482q.m167588d(null, new Function0() { // from class: com.eg.shareduicomponents.identity.common.s0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C9308t0.m36560d();
        }
    }, 1, null);

    /* renamed from: c */
    public static final AbstractC71892i.GoogleConfig m36559c() {
        throw new IllegalStateException("no GoogleConfig provider available");
    }

    /* renamed from: d */
    public static final AbstractC71892i.NaverConfig m36560d() {
        throw new IllegalStateException("no NaverConfig provider available");
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC53500u1<AbstractC71892i.GoogleConfig> m36561e() {
        return f45650a;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC53500u1<AbstractC71892i.NaverConfig> m36562f() {
        return f45651b;
    }
}
