package jc2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pz2.EnumC61722i;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: LodgingExperiments.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b$\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0003\u001a\u0011\u0010\u000b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0011\u0010\f\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\f\u0010\u0003\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\r\u0010\u0003\u001a\u0011\u0010\u000e\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u0003\u001a\u0011\u0010\u000f\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0003\u001a\u0011\u0010\u0010\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0003\u001a\u0011\u0010\u0011\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0003\u001a\u0011\u0010\u0012\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0003\u001a\u0011\u0010\u0013\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0003\u001a\u0011\u0010\u0014\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0003\u001a\u001b\u0010\u0016\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0003\u001a\u0011\u0010\u0019\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0003\u001a\u0011\u0010\u001a\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0003\u001a\u0011\u0010\u001b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u0003\u001a\u0011\u0010\u001c\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0003\u001a\u0011\u0010\u001d\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u0003\u001a\u0011\u0010\u001e\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u0003\u001a\u0011\u0010\u001f\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u0003\u001a\u0011\u0010 \u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b \u0010\u0003\u001a\u0011\u0010!\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b!\u0010\u0003\u001a\u0011\u0010\"\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\"\u0010\u0003\u001a\u0011\u0010#\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b#\u0010\u0003\u001a\u0011\u0010$\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b$\u0010\u0003¨\u0006%"}, m122960d2 = {"Ltz2/o;", "", "C", "(Ltz2/o;)Z", "n", "B", "d", "k", "z", Defaults.ABLY_VERSION_PARAM, "e", "y", PhoneLaunchActivity.TAG, "u", "t", "o", "l", "A", "F", "g", "h", "logExperiment", "i", "(Ltz2/o;Z)Z", "E", "G", "D", "r", "s", "q", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "m", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "w", "x", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jc2.a */
/* loaded from: classes19.dex */
public final class C36490a {
    /* renamed from: A */
    public static final boolean m108997A(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322414K2.getId()).isControl();
    }

    /* renamed from: B */
    public static final boolean m108998B(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322411K.getId()).getBucketValue() != EnumC61722i.f245439f;
    }

    /* renamed from: C */
    public static final boolean m108999C(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322406J.getId()).getBucketValue() != EnumC61722i.f245439f;
    }

    /* renamed from: D */
    public static final boolean m109000D(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322434O2.getId()).isControl();
    }

    /* renamed from: E */
    public static final boolean m109001E(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return m109000D(abstractC74583o) || m109003G(abstractC74583o);
    }

    /* renamed from: F */
    public static final boolean m109002F(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322424M2.getId()).isControl();
    }

    /* renamed from: G */
    public static final boolean m109003G(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322449R2.getId()).isControl();
    }

    /* renamed from: a */
    public static final boolean m109004a(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322587w3.getId()).isVariant1();
    }

    /* renamed from: b */
    public static final boolean m109005b(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322384E2.getId()).isVariant1();
    }

    /* renamed from: c */
    public static final boolean m109006c(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322379D2.getId()).isVariant1();
    }

    /* renamed from: d */
    public static final boolean m109007d(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322585w1.getId()).isVariant1();
    }

    /* renamed from: e */
    public static final boolean m109008e(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322590x1.getId()).isVariant1();
    }

    /* renamed from: f */
    public static final boolean m109009f(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322388F1.getId()).isVariant1();
    }

    /* renamed from: g */
    public static final boolean m109010g(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        EnumC78671a enumC78671a = EnumC78671a.f322414K2;
        return abstractC74583o.resolveExperiment(enumC78671a.getId()).isVariant2() || abstractC74583o.resolveExperiment(enumC78671a.getId()).isVariant3();
    }

    /* renamed from: h */
    public static final boolean m109011h(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322454S2.getId()).isControl();
    }

    /* renamed from: i */
    public static final boolean m109012i(@NotNull AbstractC74583o abstractC74583o, boolean z14) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return z14 ? !abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322459T2.getId()).isControl() : !abstractC74583o.resolveExperiment(EnumC78671a.f322459T2.getId()).isControl();
    }

    /* renamed from: j */
    public static /* synthetic */ boolean m109013j(AbstractC74583o abstractC74583o, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m109012i(abstractC74583o, z14);
    }

    /* renamed from: k */
    public static final boolean m109014k(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322393G1.getId()).isVariant1();
    }

    /* renamed from: l */
    public static final boolean m109015l(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322409J2.getId()).isControl();
    }

    /* renamed from: m */
    public static final boolean m109016m(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322364A2.getId()).isVariant1();
    }

    /* renamed from: n */
    public static final boolean m109017n(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322595y1.getId()).isControl();
    }

    /* renamed from: o */
    public static final boolean m109018o(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322543m2.getId()).isControl();
    }

    /* renamed from: p */
    public static final boolean m109019p(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322398H1.getId()).isVariant1();
    }

    /* renamed from: q */
    public static final boolean m109020q(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322374C2.getId()).isVariant1();
    }

    /* renamed from: r */
    public static final boolean m109021r(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322368B1.getId()).isVariant1();
    }

    /* renamed from: s */
    public static final boolean m109022s(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322369B2.getId()).isVariant1();
    }

    /* renamed from: t */
    public static final boolean m109023t(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322544m3.getId()).isVariant2();
    }

    /* renamed from: u */
    public static final boolean m109024u(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322544m3.getId()).isControl();
    }

    /* renamed from: v */
    public static final boolean m109025v(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322397H0.getId()).isVariant1();
    }

    /* renamed from: w */
    public static final boolean m109026w(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322484Y2.getId()).isVariant2();
    }

    /* renamed from: x */
    public static final boolean m109027x(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322434O2.getId()).isVariant2();
    }

    /* renamed from: y */
    public static final boolean m109028y(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322488Z1.getId()).isVariant1();
    }

    /* renamed from: z */
    public static final boolean m109029z(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322362A0.getId()).isVariant1();
    }
}
