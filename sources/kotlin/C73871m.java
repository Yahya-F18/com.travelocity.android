package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21573d;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hn0;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p479oj.LoyaltyEGDSInlineLinkFragment;
import p724x1.C81400d;
import p724x1.SpanStyle;
import p724x1.TextStyle;
import p724x1.UrlAnnotation;

/* compiled from: LoyaltyInlineLink.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Loj/x;", "link", "Lx1/d;", "b", "(Loj/x;Landroidx/compose/runtime/a;I)Lx1/d;", "Lmd0/hn0;", "size", "Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/hn0;Landroidx/compose/runtime/a;I)Lx1/v0;", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tp1.m */
/* loaded from: classes18.dex */
public final class C73871m {

    /* compiled from: LoyaltyInlineLink.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.m$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f298439a;

        static {
            int[] iArr = new int[hn0.values().length];
            try {
                iArr[hn0.f192393i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hn0.f192392h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[hn0.f192391g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f298439a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final TextStyle m232975a(@NotNull hn0 size, InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228493e0;
        Intrinsics.checkNotNullParameter(size, "size");
        interfaceC3048a.mo12271u(-2002584946);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2002584946, i14, -1, "com.eg.shareduicomponents.common.getLinkTextStyle (LoyaltyInlineLink.kt:57)");
        }
        int i15 = a.f298439a[size.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1637908491);
            textStyleM228493e0 = C72522f.f292892a.m228493e0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(1637910636);
            textStyleM228493e0 = C72522f.f292892a.m228491d0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else if (i15 != 3) {
            interfaceC3048a.mo12271u(1637914444);
            textStyleM228493e0 = C72522f.f292892a.m228491d0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1637912779);
            textStyleM228493e0 = C72522f.f292892a.m228489c0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM228493e0;
    }

    @NotNull
    /* renamed from: b */
    public static final C81400d m232976b(@NotNull LoyaltyEGDSInlineLinkFragment link, InterfaceC3048a interfaceC3048a, int i14) {
        int iM257457p;
        Intrinsics.checkNotNullParameter(link, "link");
        interfaceC3048a.mo12271u(-1145369826);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1145369826, i14, -1, "com.eg.shareduicomponents.common.loyaltyInlineLink (LoyaltyInlineLink.kt:22)");
        }
        TextStyle textStyleM232975a = m232975a(link.getSize(), interfaceC3048a, 0);
        C81400d.a aVar = new C81400d.a(0, 1, null);
        int iM257456o = aVar.m257456o(new SpanStyle(C18516a.f60310a.m46993Jo(interfaceC3048a, C18516a.f60311b), textStyleM232975a.m257820l(), textStyleM232975a.m257823o(), null, null, C21573d.m63398a(), null, 0L, null, null, null, 0L, !link.getDisabled() ? C33520k.INSTANCE.m99541d() : textStyleM232975a.m257798B(), null, null, null, 61400, null));
        try {
            if (!link.getDisabled()) {
                LoyaltyEGDSInlineLinkFragment.OnHttpURI onHttpURI = link.getAction().getResource().getOnHttpURI();
                if (onHttpURI != null) {
                    iM257457p = aVar.m257457p(new UrlAnnotation(link.getAction().getUseRelativePath() ? onHttpURI.getRelativePath() : link.getAction().getResource().getValue()));
                    try {
                        aVar.m257448g(link.getText());
                        Unit unit = Unit.f159932a;
                        aVar.m257453l(iM257457p);
                    } finally {
                    }
                } else {
                    iM257457p = aVar.m257457p(new UrlAnnotation(link.getAction().getResource().getValue()));
                    try {
                        aVar.m257448g(link.getText());
                        Unit unit2 = Unit.f159932a;
                        aVar.m257453l(iM257457p);
                    } finally {
                    }
                }
            }
            Unit unit3 = Unit.f159932a;
            aVar.m257453l(iM257456o);
            C81400d c81400dM257458q = aVar.m257458q();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c81400dM257458q;
        } catch (Throwable th4) {
            aVar.m257453l(iM257456o);
            throw th4;
        }
    }
}
