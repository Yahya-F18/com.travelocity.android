package ah2;

import ah2.C0995x0;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import ge.EgdsIconRating;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import qr1.IconRatingVO;
import sy.PropertyOverview;
import sy.PropertySummaryHeader;
import uz2.AbstractC76863d;

/* compiled from: LodgingPropertySummaryHeader.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\f\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0018\u001a\u00020\r*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lsy/yo;", "state", "", "propertyName", "badgeText", "", "j", "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "result", "l", "Lqr1/i;", "data", "h", "(Luz2/d;Landroidx/compose/runtime/a;I)V", "dataState", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "p", "(Lsy/yo;Ljava/lang/String;)Ljava/lang/String;", "Lge/i4;", "iconToken", "q", "(Lge/i4;Ljava/lang/String;)Lqr1/i;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.x0 */
/* loaded from: classes19.dex */
public final class C0995x0 {

    /* compiled from: LodgingPropertySummaryHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.x0$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertySummaryHeader.Summary f4882d;

        public a(PropertySummaryHeader.Summary summary) {
            this.f4882d = summary;
        }

        /* renamed from: a */
        public final void m3087a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(937533242, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummaryHeaderViewContent.<anonymous>.<anonymous> (LodgingPropertySummaryHeader.kt:95)");
            }
            PropertySummaryHeader.Summary summary = this.f4882d;
            C18465v0.m46468a(String.valueOf(summary != null ? summary.getLatinAlphabetName() : null), new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "propertyLatinName"), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m3087a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertySummaryHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ah2.x0$b */
    public static final class b implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PropertySummaryHeader> f4883d;

        /* renamed from: e */
        public final /* synthetic */ PropertySummaryHeader.Summary f4884e;

        public b(AbstractC76863d<PropertySummaryHeader> abstractC76863d, PropertySummaryHeader.Summary summary) {
            this.f4883d = abstractC76863d;
            this.f4884e = summary;
        }

        /* renamed from: h */
        public static final IconRatingVO m3089h(PropertySummaryHeader.Summary summary, PropertySummaryHeader propertySummaryHeader) {
            PropertySummaryHeader.Summary summary2;
            PropertySummaryHeader.Overview overview;
            PropertyOverview propertyOverview;
            PropertyOverview.PropertyRating propertyRating;
            EgdsIconRating egdsIconRating;
            PropertySummaryHeader.StarRatingIcon starRatingIcon;
            String token = null;
            if (propertySummaryHeader == null || (summary2 = propertySummaryHeader.getSummary()) == null || (overview = summary2.getOverview()) == null || (propertyOverview = overview.getPropertyOverview()) == null || (propertyRating = propertyOverview.getPropertyRating()) == null || (egdsIconRating = propertyRating.getEgdsIconRating()) == null) {
                return null;
            }
            if (summary != null && (starRatingIcon = summary.getStarRatingIcon()) != null) {
                token = starRatingIcon.getToken();
            }
            return C0995x0.m3086q(egdsIconRating, token);
        }

        /* renamed from: g */
        public final void m3090g(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-177492061, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummaryHeaderViewContent.<anonymous>.<anonymous> (LodgingPropertySummaryHeader.kt:110)");
            }
            AbstractC76863d<PropertySummaryHeader> abstractC76863d = this.f4883d;
            interfaceC3048a.mo12271u(145816252);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f4884e);
            final PropertySummaryHeader.Summary summary = this.f4884e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ah2.y0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0995x0.b.m3089h(summary, (PropertySummaryHeader) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C0995x0.m3077h(C0961q1.m2951P(abstractC76863d, (Function1) objMo12199O), interfaceC3048a, AbstractC76863d.f311893d);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m3090g(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertySummaryHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.x0$c */
    public static final class c implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertySummaryHeader.Summary f4885d;

        public c(PropertySummaryHeader.Summary summary) {
            this.f4885d = summary;
        }

        /* renamed from: a */
        public final void m3091a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(774339778, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummaryHeaderViewContent.<anonymous>.<anonymous> (LodgingPropertySummaryHeader.kt:123)");
            }
            PropertySummaryHeader.Summary summary = this.f4885d;
            C18465v0.m46468a(String.valueOf(summary != null ? summary.getTagline() : null), new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "propertyTagline"), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m3091a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m3075f(Modifier modifier, final AbstractC76863d<PropertySummaryHeader> abstractC76863d, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(400169311);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(400169311, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertyHeadingName (LodgingPropertySummaryHeader.kt:158)");
            }
            String strM3085p = m3085p(abstractC76863d.mo240752a(), str);
            if (strM3085p != null) {
                C18465v0.m46468a(strM3085p, new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(modifier3, "PropertyName"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0995x0.m3076g(modifier3, abstractC76863d, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m3076g(Modifier modifier, AbstractC76863d abstractC76863d, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3075f(modifier, abstractC76863d, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m3077h(final AbstractC76863d<IconRatingVO> abstractC76863d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Float ratingValue;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1835694086);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1835694086, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertyIconRating (LodgingPropertySummaryHeader.kt:138)");
            }
            if (!(abstractC76863d instanceof AbstractC76863d.Loading) && !(abstractC76863d instanceof AbstractC76863d.Error)) {
                if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                IconRatingVO iconRatingVO = (IconRatingVO) success.mo240752a();
                float fFloatValue = (iconRatingVO == null || (ratingValue = iconRatingVO.getRatingValue()) == null) ? 0.0f : ratingValue.floatValue();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LodgingPropertySummaryHeaderRating");
                IconRatingVO iconRatingVO2 = (IconRatingVO) success.mo240752a();
                C18445n0.m46170a(fFloatValue, modifierM15206a, iconRatingVO2 != null ? iconRatingVO2.getUseAlternateIcon() : false, null, interfaceC3048aMo12172C, 48, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0995x0.m3078i(abstractC76863d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m3078i(AbstractC76863d abstractC76863d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m3077h(abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3079j(androidx.compose.p019ui.Modifier r13, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<sy.PropertySummaryHeader> r14, java.lang.String r15, java.lang.String r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0995x0.m3079j(androidx.compose.ui.Modifier, uz2.d, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m3080k(Modifier modifier, AbstractC76863d abstractC76863d, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3079j(modifier, abstractC76863d, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0183  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3081l(androidx.compose.p019ui.Modifier r26, final uz2.AbstractC76863d<sy.PropertySummaryHeader> r27, java.lang.String r28, java.lang.String r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0995x0.m3081l(androidx.compose.ui.Modifier, uz2.d, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m3082m(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m3083n(Modifier modifier, AbstractC76863d abstractC76863d, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3081l(modifier, abstractC76863d, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final String m3085p(PropertySummaryHeader propertySummaryHeader, String str) {
        PropertySummaryHeader.Summary summary;
        PropertySummaryHeader.Summary summary2;
        String name = (propertySummaryHeader == null || (summary2 = propertySummaryHeader.getSummary()) == null) ? null : summary2.getName();
        if (name == null || name.length() == 0) {
            return str;
        }
        if (propertySummaryHeader == null || (summary = propertySummaryHeader.getSummary()) == null) {
            return null;
        }
        return summary.getName();
    }

    @NotNull
    /* renamed from: q */
    public static final IconRatingVO m3086q(@NotNull EgdsIconRating egdsIconRating, String str) {
        Intrinsics.checkNotNullParameter(egdsIconRating, "<this>");
        return new IconRatingVO(Float.valueOf((float) egdsIconRating.getRating()), egdsIconRating.getAccessibility(), Intrinsics.m123810e(str, "BRIGHTNESS_1"), null, 8, null);
    }
}
