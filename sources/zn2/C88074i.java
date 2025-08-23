package zn2;

import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ga1.ReferAFriendBannerPresented;
import ha1.Event;
import ha1.Experience;
import ha1.Identifiers;
import ha1.ReferAFriendBannerSelected;
import java.util.UUID;
import ke.HttpURI;
import ke.Mark;
import kotlin.C20486m1;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC48249hn;
import nr1.C55919e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p415lq.UIGraphicFragment;
import p557qz.ReferAFriendBannerQuery;
import qr1.C62963h;
import rr1.AbstractC65899b;
import rr1.IconVO;
import rr1.IllustrationVO;
import rr1.MarkVO;
import rz2.C66903q;
import sb3.EnumC68177b;
import sz.RafBanner;
import sz.RafSimpleBanner;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: ReferAFriendBanner.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001aS\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aE\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001f\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010\"\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\"\u0010 ¨\u0006&²\u0006\u000e\u0010$\u001a\u00020#8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020#8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lqz/a$d;", "state", "Lmd0/hn;", "bannerLocation", "Landroidx/compose/ui/Modifier;", "modifier", "", "showBorder", "Lsb3/b;", "background", "Lkotlin/Function0;", "", "onReferAFriendClicked", "o", "(Ln0/d3;Lmd0/hn;Landroidx/compose/ui/Modifier;ZLsb3/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "data", PhoneLaunchActivity.TAG, "(Lqz/a$d;Landroidx/compose/ui/Modifier;Lmd0/hn;ZLsb3/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Llq/fi;", "graphic", "", "type", "Lkotlin/Pair;", "Lrr1/b;", "q", "(Llq/fi;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "Ltz2/v;", "tracking", "impressionAnalytics", "s", "(Ltz2/v;Lmd0/hn;Ljava/lang/String;)V", "clickAnalytics", "r", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zn2.i */
/* loaded from: classes2.dex */
public final class C88074i {
    /* renamed from: f */
    public static final void m277179f(final ReferAFriendBannerQuery.Data data, final Modifier modifier, final EnumC48249hn enumC48249hn, final boolean z14, final EnumC68177b enumC68177b, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Pair pair;
        RafSimpleBanner.Graphic graphic;
        RafSimpleBanner.Graphic graphic2;
        String title;
        InterfaceC3048a interfaceC3048a2;
        String subtitle;
        RafSimpleBanner.DarkModeGraphic darkModeGraphic;
        RafSimpleBanner.DarkModeGraphic darkModeGraphic2;
        ReferAFriendBannerQuery.Banner banner;
        RafBanner rafBanner;
        RafBanner.OnRAFSimpleBanner onRAFSimpleBanner;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1829910299);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC48249hn) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC68177b) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1829910299, i15, -1, "com.eg.shareduicomponents.raf.OnSuccess (ReferAFriendBanner.kt:80)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1901433014);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = UUID.randomUUID().toString();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            String str = (String) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Intrinsics.m123812g(str);
            interfaceC3048aMo12172C.mo12271u(1901434926);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1901436590);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            ReferAFriendBannerQuery.ReferAFriendBanner referAFriendBanner = data.getReferAFriendBanner();
            String str2 = null;
            RafSimpleBanner rafSimpleBanner = (referAFriendBanner == null || (banner = referAFriendBanner.getBanner()) == null || (rafBanner = banner.getRafBanner()) == null || (onRAFSimpleBanner = rafBanner.getOnRAFSimpleBanner()) == null) ? null : onRAFSimpleBanner.getRafSimpleBanner();
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                UIGraphicFragment uIGraphicFragment = (rafSimpleBanner == null || (darkModeGraphic2 = rafSimpleBanner.getDarkModeGraphic()) == null) ? null : darkModeGraphic2.getUIGraphicFragment();
                if (rafSimpleBanner != null && (darkModeGraphic = rafSimpleBanner.getDarkModeGraphic()) != null) {
                    str2 = darkModeGraphic.get__typename();
                }
                pair = new Pair(uIGraphicFragment, str2);
            } else {
                UIGraphicFragment uIGraphicFragment2 = (rafSimpleBanner == null || (graphic2 = rafSimpleBanner.getGraphic()) == null) ? null : graphic2.getUIGraphicFragment();
                if (rafSimpleBanner != null && (graphic = rafSimpleBanner.getGraphic()) != null) {
                    str2 = graphic.get__typename();
                }
                pair = new Pair(uIGraphicFragment2, str2);
            }
            Pair<AbstractC65899b, String> pairM277190q = m277190q((UIGraphicFragment) pair.m122967a(), (String) pair.m122968b(), interfaceC3048aMo12172C, 0);
            AbstractC65899b abstractC65899bM122967a = pairM277190q.m122967a();
            String strM122968b = pairM277190q.m122968b();
            interfaceC3048aMo12172C.mo12271u(1901456765);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: zn2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88074i.m277187n(interfaceC53434f12, interfaceC53434f1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifier, (Function1) objMo12199O4);
            ComposableSize composableSize = new ComposableSize(m277185l(interfaceC53434f12), m277183j(interfaceC53434f1));
            interfaceC3048aMo12172C.mo12271u(1901468820);
            int i16 = i15 & 896;
            boolean zMo12203Q = (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: zn2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88074i.m277180g(tracking, enumC48249hn, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O5, 44, null);
            String str3 = "";
            if (rafSimpleBanner == null || (title = rafSimpleBanner.getTitle()) == null) {
                title = "";
            }
            if (rafSimpleBanner != null && (subtitle = rafSimpleBanner.getSubtitle()) != null) {
                str3 = subtitle;
            }
            interfaceC3048aMo12172C.mo12271u(1901478405);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 458752) == 131072);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: zn2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88074i.m277181h(tracking, enumC48249hn, data, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C20486m1.m59757z(modifierM245735z, title, str3, abstractC65899bM122967a, (Function0) objMo12199O6, z14, null, null, null, null, null, null, strM122968b, null, null, null, null, enumC68177b, false, interfaceC3048a2, (i15 << 6) & 458752, (i15 << 9) & 29360128, 389056);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zn2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88074i.m277182i(data, modifier, enumC48249hn, z14, enumC68177b, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m277180g(InterfaceC74590v interfaceC74590v, EnumC48249hn enumC48249hn, ReferAFriendBannerQuery.Data data) {
        ReferAFriendBannerQuery.ReferAFriendBanner referAFriendBanner = data.getReferAFriendBanner();
        m277192s(interfaceC74590v, enumC48249hn, referAFriendBanner != null ? referAFriendBanner.getImpressionAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m277181h(InterfaceC74590v interfaceC74590v, EnumC48249hn enumC48249hn, ReferAFriendBannerQuery.Data data, Function0 function0) {
        ReferAFriendBannerQuery.ReferAFriendBanner referAFriendBanner = data.getReferAFriendBanner();
        m277191r(interfaceC74590v, enumC48249hn, referAFriendBanner != null ? referAFriendBanner.getClickAnalytics() : null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m277182i(ReferAFriendBannerQuery.Data data, Modifier modifier, EnumC48249hn enumC48249hn, boolean z14, EnumC68177b enumC68177b, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277179f(data, modifier, enumC48249hn, z14, enumC68177b, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final int m277183j(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: k */
    public static final void m277184k(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: l */
    public static final int m277185l(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: m */
    public static final void m277186m(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: n */
    public static final Unit m277187n(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m277186m(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m277184k(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m277188o(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ReferAFriendBannerQuery.Data>> state, @NotNull final EnumC48249hn bannerLocation, Modifier modifier, final boolean z14, @NotNull final EnumC68177b background, @NotNull final Function0<Unit> onReferAFriendClicked, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bannerLocation, "bannerLocation");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(onReferAFriendClicked, "onReferAFriendClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1263832535);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(bannerLocation) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(background) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onReferAFriendClicked) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1263832535, i16, -1, "com.eg.shareduicomponents.raf.ReferAFriendBanner (ReferAFriendBanner.kt:53)");
            }
            AbstractC76863d<ReferAFriendBannerQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                int i18 = ((i16 >> 3) & 112) | ((i16 << 3) & 896) | (i16 & 7168) | (57344 & i16) | (i16 & 458752);
                modifier2 = modifier;
                m277179f((ReferAFriendBannerQuery.Data) ((AbstractC76863d.Success) value).mo240752a(), modifier2, bannerLocation, z14, background, onReferAFriendClicked, interfaceC3048aMo12172C, i18);
            } else {
                modifier2 = modifier;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zn2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88074i.m277189p(state, bannerLocation, modifier3, z14, background, onReferAFriendClicked, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m277189p(InterfaceC53426d3 interfaceC53426d3, EnumC48249hn enumC48249hn, Modifier modifier, boolean z14, EnumC68177b enumC68177b, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277188o(interfaceC53426d3, enumC48249hn, modifier, z14, enumC68177b, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Pair<AbstractC65899b, String> m277190q(UIGraphicFragment uIGraphicFragment, String str, InterfaceC3048a interfaceC3048a, int i14) {
        Object obj;
        Object iconVO;
        Mark.Url url;
        HttpURI httpURI;
        interfaceC3048a.mo12271u(-1095769183);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1095769183, i14, -1, "com.eg.shareduicomponents.raf.getGraphic (ReferAFriendBanner.kt:128)");
        }
        Object value = null;
        if (uIGraphicFragment == null || str == null || str.length() == 0) {
            Pair<AbstractC65899b, String> pair = new Pair<>(null, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return pair;
        }
        if (str == null) {
            interfaceC3048a.mo12271u(-498584041);
            interfaceC3048a.mo12262r();
            obj = null;
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode == 2273433) {
                if (str.equals("Icon")) {
                    interfaceC3048a.mo12271u(-498845092);
                    UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
                    Icon icon = onIcon != null ? onIcon.getIcon() : null;
                    String token = icon != null ? icon.getToken() : null;
                    Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
                    if (numM195972m != null) {
                        iconVO = new IconVO(numM195972m.intValue(), icon.getDescription(), null, null, null, null, 60, null);
                        Unit unit = Unit.f159932a;
                    } else {
                        iconVO = null;
                    }
                    interfaceC3048a.mo12262r();
                    obj = value;
                    value = iconVO;
                }
                interfaceC3048a.mo12271u(-498584041);
                interfaceC3048a.mo12262r();
                obj = null;
            } else if (iHashCode != 2390765) {
                if (iHashCode == 1056291184 && str.equals("Illustration")) {
                    interfaceC3048a.mo12271u(-499201437);
                    UIGraphicFragment.OnIllustration onIllustration = uIGraphicFragment.getOnIllustration();
                    String id4 = onIllustration != null ? onIllustration.getId() : null;
                    Integer numM195972m2 = id4 == null ? null : C62963h.m195972m(id4, null, interfaceC3048a, 0, 1);
                    if (numM195972m2 != null) {
                        iconVO = new IllustrationVO(numM195972m2.intValue(), onIllustration.getDescription(), onIllustration.getLink());
                        Unit unit2 = Unit.f159932a;
                    } else {
                        iconVO = null;
                    }
                    interfaceC3048a.mo12262r();
                    obj = value;
                    value = iconVO;
                }
                interfaceC3048a.mo12271u(-498584041);
                interfaceC3048a.mo12262r();
                obj = null;
            } else {
                if (str.equals("Mark")) {
                    interfaceC3048a.mo12271u(-499538686);
                    UIGraphicFragment.OnMark onMark = uIGraphicFragment.getOnMark();
                    Mark mark = onMark != null ? onMark.getMark() : null;
                    String token2 = mark != null ? mark.getToken() : null;
                    Integer numM195972m3 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048a, 0, 1);
                    iconVO = numM195972m3 != null ? new MarkVO(numM195972m3.intValue(), mark.getDescription(), null, null, 12, null) : null;
                    if (mark != null && (url = mark.getUrl()) != null && (httpURI = url.getHttpURI()) != null) {
                        value = httpURI.getValue();
                    }
                    interfaceC3048a.mo12262r();
                    obj = value;
                    value = iconVO;
                }
                interfaceC3048a.mo12271u(-498584041);
                interfaceC3048a.mo12262r();
                obj = null;
            }
        }
        Pair<AbstractC65899b, String> pair2 = new Pair<>(value, obj);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair2;
    }

    /* renamed from: r */
    public static final void m277191r(InterfaceC74590v interfaceC74590v, EnumC48249hn enumC48249hn, String str) {
        C55919e.INSTANCE.m174481a(interfaceC74590v, new ReferAFriendBannerSelected(new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Identifiers(null, null, 3, null), new Experience(enumC48249hn.name(), null, null, null, null, 30, null), null, 8, null), str);
    }

    /* renamed from: s */
    public static final void m277192s(InterfaceC74590v interfaceC74590v, EnumC48249hn enumC48249hn, String str) {
        C55919e.INSTANCE.m174481a(interfaceC74590v, new ReferAFriendBannerPresented(new ga1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new ga1.Identifiers(null, null, 3, null), new ga1.Experience(enumC48249hn.name(), null, null, null, null, 30, null), null, 8, null), str);
    }
}
