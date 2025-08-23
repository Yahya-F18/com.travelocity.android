package le3;

import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import le3.AbstractC43729c;
import org.jetbrains.annotations.NotNull;
import p226f1.Stroke;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p724x1.C81427q0;
import p724x1.C81429r0;
import p724x1.TextStyle;

/* compiled from: EGDSMapPinData.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJb\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010)\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u0010#\"\u0004\b9\u0010:R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00107\u001a\u0004\b;\u0010#\"\u0004\b<\u0010:R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010=\u001a\u0004\b>\u0010%\"\u0004\b?\u0010@R$\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00107\u001a\u0004\b6\u0010#\"\u0004\bA\u0010:R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006G"}, m122960d2 = {"Lle3/a;", "", "", "selected", "saved", "Lle3/c;", "pinType", "", "pinText", "pinSubText", "", "obfuscateRingRadius", "contentDescription", "Lle3/b;", "textPosition", "<init>", "(ZZLle3/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lle3/b;)V", "Ll2/h;", "g", "(Landroidx/compose/runtime/a;I)F", "isLabel", "Lx1/v0;", "k", "(ZLandroidx/compose/runtime/a;I)Lx1/v0;", TextNodeElement.JSON_PROPERTY_TEXT, "style", "l", "(Ljava/lang/String;Lx1/v0;Landroidx/compose/runtime/a;I)F", "Lkotlin/Pair;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "b", "(ZZLle3/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lle3/b;)Lle3/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "j", "()Z", "setSelected", "(Z)V", "i", "setSaved", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lle3/c;", "h", "()Lle3/c;", "setPinType", "(Lle3/c;)V", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "setPinText", "(Ljava/lang/String;)V", "e", "setPinSubText", "I", "getObfuscateRingRadius", "setObfuscateRingRadius", "(I)V", "setContentDescription", "Lle3/b;", "getTextPosition", "()Lle3/b;", "setTextPosition", "(Lle3/b;)V", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: le3.a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EGDSMapPinData {

    /* renamed from: i */
    public static final int f175081i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean selected;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean saved;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public AbstractC43729c pinType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public String pinText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public String pinSubText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public int obfuscateRingRadius;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public String contentDescription;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public EnumC43728b textPosition;

    public EGDSMapPinData(boolean z14, boolean z15, @NotNull AbstractC43729c pinType, @NotNull String pinText, @NotNull String pinSubText, int i14, String str, @NotNull EnumC43728b textPosition) {
        Intrinsics.checkNotNullParameter(pinType, "pinType");
        Intrinsics.checkNotNullParameter(pinText, "pinText");
        Intrinsics.checkNotNullParameter(pinSubText, "pinSubText");
        Intrinsics.checkNotNullParameter(textPosition, "textPosition");
        this.selected = z14;
        this.saved = z15;
        this.pinType = pinType;
        this.pinText = pinText;
        this.pinSubText = pinSubText;
        this.obfuscateRingRadius = i14;
        this.contentDescription = str;
        this.textPosition = textPosition;
    }

    /* renamed from: c */
    public static /* synthetic */ EGDSMapPinData m137267c(EGDSMapPinData eGDSMapPinData, boolean z14, boolean z15, AbstractC43729c abstractC43729c, String str, String str2, int i14, String str3, EnumC43728b enumC43728b, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            z14 = eGDSMapPinData.selected;
        }
        if ((i15 & 2) != 0) {
            z15 = eGDSMapPinData.saved;
        }
        if ((i15 & 4) != 0) {
            abstractC43729c = eGDSMapPinData.pinType;
        }
        if ((i15 & 8) != 0) {
            str = eGDSMapPinData.pinText;
        }
        if ((i15 & 16) != 0) {
            str2 = eGDSMapPinData.pinSubText;
        }
        if ((i15 & 32) != 0) {
            i14 = eGDSMapPinData.obfuscateRingRadius;
        }
        if ((i15 & 64) != 0) {
            str3 = eGDSMapPinData.contentDescription;
        }
        if ((i15 & 128) != 0) {
            enumC43728b = eGDSMapPinData.textPosition;
        }
        String str4 = str3;
        EnumC43728b enumC43728b2 = enumC43728b;
        String str5 = str2;
        int i16 = i14;
        return eGDSMapPinData.m137269b(z14, z15, abstractC43729c, str, str5, i16, str4, enumC43728b2);
    }

    @NotNull
    /* renamed from: a */
    public final Pair<Float, Float> m137268a(InterfaceC3048a interfaceC3048a, int i14) {
        Pair<Float, Float> pairM122991a;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.5f);
        interfaceC3048a.mo12271u(-1912210361);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1912210361, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinData.calculateAnchorPoint (EGDSMapPinData.kt:41)");
        }
        float fM137273g = m137273g(interfaceC3048a, i14 & 14);
        AbstractC43729c abstractC43729c = this.pinType;
        if ((abstractC43729c instanceof AbstractC43729c.j) || (abstractC43729c instanceof AbstractC43729c.m) || (abstractC43729c instanceof AbstractC43729c.d)) {
            interfaceC3048a.mo12271u(653441809);
            interfaceC3048a.mo12262r();
            pairM122991a = TuplesKt.m122991a(fValueOf2, fValueOf);
        } else if (abstractC43729c instanceof AbstractC43729c.e) {
            interfaceC3048a.mo12271u(653444337);
            interfaceC3048a.mo12262r();
            pairM122991a = TuplesKt.m122991a(fValueOf2, fValueOf2);
        } else if (abstractC43729c instanceof AbstractC43729c.h) {
            interfaceC3048a.mo12271u(-1217975386);
            AbstractC43729c.h hVar = (AbstractC43729c.h) abstractC43729c;
            C42759h c42759hM134760k = C42759h.m134760k(hVar.getRingRadius());
            if (Float.isNaN(c42759hM134760k.m134769v())) {
                c42759hM134760k = null;
            }
            interfaceC3048a.mo12271u(653448044);
            float fM134762p = c42759hM134760k == null ? C42759h.m134762p(C18518c.f60317a.m48484v4(interfaceC3048a, C18518c.f60318b) / 2) : c42759hM134760k.m134769v();
            interfaceC3048a.mo12262r();
            float f14 = 2;
            float fM134762p2 = C42759h.m134762p(Math.max(hVar.mo137290p(interfaceC3048a, 0), C42759h.m134762p(fM134762p * f14)));
            pairM122991a = TuplesKt.m122991a(Float.valueOf(C42759h.m134762p(fM134762p2 / f14) / C42759h.m134762p(C42759h.m134762p(fM134762p2 + fM137273g) - (C42759h.m134761m(fM134762p, C42759h.m134762p(hVar.mo137290p(interfaceC3048a, 0) / f14)) < 0 ? C42759h.m134762p(0) : C42759h.m134762p(C42759h.m134762p(fM134762p2 / f14) - C42759h.m134762p(hVar.mo137290p(interfaceC3048a, 0) / f14))))), fValueOf2);
            interfaceC3048a.mo12262r();
        } else if ((abstractC43729c instanceof AbstractC43729c.f) || (abstractC43729c instanceof AbstractC43729c.g) || (abstractC43729c instanceof AbstractC43729c.b)) {
            interfaceC3048a.mo12271u(653464768);
            pairM122991a = TuplesKt.m122991a(Float.valueOf(C42759h.m134762p(abstractC43729c.mo137290p(interfaceC3048a, 0) / 2) / C42759h.m134762p(abstractC43729c.mo137290p(interfaceC3048a, 0) + fM137273g)), fValueOf);
            interfaceC3048a.mo12262r();
        } else if ((abstractC43729c instanceof AbstractC43729c.l) || Intrinsics.m123810e(abstractC43729c, AbstractC43729c.n.f175107b)) {
            interfaceC3048a.mo12271u(653469489);
            interfaceC3048a.mo12262r();
            pairM122991a = TuplesKt.m122991a(fValueOf2, fValueOf2);
        } else {
            interfaceC3048a.mo12271u(653470897);
            interfaceC3048a.mo12262r();
            pairM122991a = TuplesKt.m122991a(fValueOf2, fValueOf);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairM122991a;
    }

    @NotNull
    /* renamed from: b */
    public final EGDSMapPinData m137269b(boolean selected, boolean saved, @NotNull AbstractC43729c pinType, @NotNull String pinText, @NotNull String pinSubText, int obfuscateRingRadius, String contentDescription, @NotNull EnumC43728b textPosition) {
        Intrinsics.checkNotNullParameter(pinType, "pinType");
        Intrinsics.checkNotNullParameter(pinText, "pinText");
        Intrinsics.checkNotNullParameter(pinSubText, "pinSubText");
        Intrinsics.checkNotNullParameter(textPosition, "textPosition");
        return new EGDSMapPinData(selected, saved, pinType, pinText, pinSubText, obfuscateRingRadius, contentDescription, textPosition);
    }

    /* renamed from: d, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPinSubText() {
        return this.pinSubText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSMapPinData)) {
            return false;
        }
        EGDSMapPinData eGDSMapPinData = (EGDSMapPinData) other;
        return this.selected == eGDSMapPinData.selected && this.saved == eGDSMapPinData.saved && Intrinsics.m123810e(this.pinType, eGDSMapPinData.pinType) && Intrinsics.m123810e(this.pinText, eGDSMapPinData.pinText) && Intrinsics.m123810e(this.pinSubText, eGDSMapPinData.pinSubText) && this.obfuscateRingRadius == eGDSMapPinData.obfuscateRingRadius && Intrinsics.m123810e(this.contentDescription, eGDSMapPinData.contentDescription) && this.textPosition == eGDSMapPinData.textPosition;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPinText() {
        return this.pinText;
    }

    /* renamed from: g */
    public final float m137273g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1000021076);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1000021076, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinData.getPinTextWidth (EGDSMapPinData.kt:68)");
        }
        int i15 = ((i14 << 3) & 112) | 6;
        int i16 = (i14 << 6) & 896;
        float fM134762p = C42759h.m134762p(Math.max(m137278l(this.pinText, m137277k(true, interfaceC3048a, i15), interfaceC3048a, i16), m137278l(this.pinSubText, m137277k(false, interfaceC3048a, i15), interfaceC3048a, i16)));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final AbstractC43729c getPinType() {
        return this.pinType;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Boolean.hashCode(this.selected) * 31) + Boolean.hashCode(this.saved)) * 31) + this.pinType.hashCode()) * 31) + this.pinText.hashCode()) * 31) + this.pinSubText.hashCode()) * 31) + Integer.hashCode(this.obfuscateRingRadius)) * 31;
        String str = this.contentDescription;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.textPosition.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getSaved() {
        return this.saved;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* renamed from: k */
    public final TextStyle m137277k(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228507l0;
        interfaceC3048a.mo12271u(1058008430);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1058008430, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinData.getTextStyle (EGDSMapPinData.kt:74)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(149111718);
            if (this.pinType instanceof AbstractC43729c.f) {
                interfaceC3048a.mo12271u(697548921);
                textStyleM228507l0 = C72522f.f292892a.m228505k0(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(697550829);
                textStyleM228507l0 = C72522f.f292892a.m228501i0(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(697552316);
            textStyleM228507l0 = C72522f.f292892a.m228507l0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        }
        TextStyle textStyle = textStyleM228507l0;
        TextStyle textStyleM257796c = TextStyle.m257796c(textStyle, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, new Stroke(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(this.pinType.mo137288n(interfaceC3048a, 0)) * 2, 0.0f, 0, 0, null, 30, null), 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16236543, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM257796c;
    }

    /* renamed from: l */
    public final float m137278l(String str, TextStyle textStyle, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1182016056);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1182016056, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinData.measureTextWidth (EGDSMapPinData.kt:89)");
        }
        float fMo6764w = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6764w(C42769r.m134846g(C81427q0.m257741b(C81429r0.m257750a(0, interfaceC3048a, 0, 1), str, textStyle, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6764w;
    }

    @NotNull
    public String toString() {
        return "EGDSMapPinData(selected=" + this.selected + ", saved=" + this.saved + ", pinType=" + this.pinType + ", pinText=" + this.pinText + ", pinSubText=" + this.pinSubText + ", obfuscateRingRadius=" + this.obfuscateRingRadius + ", contentDescription=" + this.contentDescription + ", textPosition=" + this.textPosition + ")";
    }

    public /* synthetic */ EGDSMapPinData(boolean z14, boolean z15, AbstractC43729c abstractC43729c, String str, String str2, int i14, String str3, EnumC43728b enumC43728b, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? false : z14, (i15 & 2) != 0 ? false : z15, abstractC43729c, (i15 & 8) != 0 ? "" : str, (i15 & 16) != 0 ? "" : str2, (i15 & 32) != 0 ? 50 : i14, (i15 & 64) != 0 ? null : str3, (i15 & 128) != 0 ? EnumC43728b.f175090d : enumC43728b);
    }
}
