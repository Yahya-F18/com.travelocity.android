package lc3;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ec3.InterfaceC24583d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSDateSelectorAttributes.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017B\u008d\u0001\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b$\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b,\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b)\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b+\u0010\u001dR#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b'\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b0\u0010\u001dR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b3\u00106R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u001b\u00107\u001a\u0004\b/\u00108R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b4\u0010\u001a¨\u00069"}, m122960d2 = {"Llc3/a;", "", "", "hasDatePlayback", "isDateless", "isSingle", "autoSubmit", "", "startDatePlaceholder", "endDatePlaceholder", "clearButtonLabel", "clearButtonOnClickLabel", "Lkotlin/Function1;", "Lec3/d;", "", "clearButtonClicked", "submitButtonLabel", "Llc3/d;", "type", "Lkotlin/Function0;", "selectorAlertContent", "withAlertContentDefaultPadding", "<init>", "(ZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Llc3/d;Lkotlin/jvm/functions/Function2;Z)V", "(ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Llc3/d;Lkotlin/jvm/functions/Function2;)V", "m", "()Z", "l", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PhoneLaunchActivity.TAG, "b", "n", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "o", "d", "e", "Ljava/lang/String;", "h", "g", "i", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "j", "k", "Llc3/d;", "()Llc3/d;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: lc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSDateSelectorAttributes {

    /* renamed from: n */
    public static final int f174667n = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean hasDatePlayback;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isDateless;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isSingle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean autoSubmit;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startDatePlaceholder;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endDatePlaceholder;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String clearButtonLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String clearButtonOnClickLabel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<InterfaceC24583d, Unit> clearButtonClicked;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String submitButtonLabel;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC43620d type;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Function2<InterfaceC3048a, Integer, Unit> selectorAlertContent;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean withAlertContentDefaultPadding;

    /* compiled from: EGDSDateSelectorAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lec3/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lec3/d;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: lc3.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC24583d, Unit> {

        /* renamed from: d */
        public static final a f174681d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m137038a(@NotNull InterfaceC24583d it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24583d interfaceC24583d) {
            m137038a(interfaceC24583d);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSDateSelectorAttributes(boolean z14, boolean z15, boolean z16, boolean z17, @NotNull String startDatePlaceholder, @NotNull String endDatePlaceholder, String str, String str2, @NotNull Function1<? super InterfaceC24583d, Unit> clearButtonClicked, String str3, @NotNull AbstractC43620d type, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z18) {
        Intrinsics.checkNotNullParameter(startDatePlaceholder, "startDatePlaceholder");
        Intrinsics.checkNotNullParameter(endDatePlaceholder, "endDatePlaceholder");
        Intrinsics.checkNotNullParameter(clearButtonClicked, "clearButtonClicked");
        Intrinsics.checkNotNullParameter(type, "type");
        this.hasDatePlayback = z14;
        this.isDateless = z15;
        this.isSingle = z16;
        this.autoSubmit = z17;
        this.startDatePlaceholder = startDatePlaceholder;
        this.endDatePlaceholder = endDatePlaceholder;
        this.clearButtonLabel = str;
        this.clearButtonOnClickLabel = str2;
        this.clearButtonClicked = clearButtonClicked;
        this.submitButtonLabel = str3;
        this.type = type;
        this.selectorAlertContent = function2;
        this.withAlertContentDefaultPadding = z18;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAutoSubmit() {
        return this.autoSubmit;
    }

    @NotNull
    /* renamed from: b */
    public final Function1<InterfaceC24583d, Unit> m137024b() {
        return this.clearButtonClicked;
    }

    /* renamed from: c, reason: from getter */
    public final String getClearButtonLabel() {
        return this.clearButtonLabel;
    }

    /* renamed from: d, reason: from getter */
    public final String getClearButtonOnClickLabel() {
        return this.clearButtonOnClickLabel;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getEndDatePlaceholder() {
        return this.endDatePlaceholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSDateSelectorAttributes)) {
            return false;
        }
        EGDSDateSelectorAttributes eGDSDateSelectorAttributes = (EGDSDateSelectorAttributes) other;
        return this.hasDatePlayback == eGDSDateSelectorAttributes.hasDatePlayback && this.isDateless == eGDSDateSelectorAttributes.isDateless && this.isSingle == eGDSDateSelectorAttributes.isSingle && this.autoSubmit == eGDSDateSelectorAttributes.autoSubmit && Intrinsics.m123810e(this.startDatePlaceholder, eGDSDateSelectorAttributes.startDatePlaceholder) && Intrinsics.m123810e(this.endDatePlaceholder, eGDSDateSelectorAttributes.endDatePlaceholder) && Intrinsics.m123810e(this.clearButtonLabel, eGDSDateSelectorAttributes.clearButtonLabel) && Intrinsics.m123810e(this.clearButtonOnClickLabel, eGDSDateSelectorAttributes.clearButtonOnClickLabel) && Intrinsics.m123810e(this.clearButtonClicked, eGDSDateSelectorAttributes.clearButtonClicked) && Intrinsics.m123810e(this.submitButtonLabel, eGDSDateSelectorAttributes.submitButtonLabel) && Intrinsics.m123810e(this.type, eGDSDateSelectorAttributes.type) && Intrinsics.m123810e(this.selectorAlertContent, eGDSDateSelectorAttributes.selectorAlertContent) && this.withAlertContentDefaultPadding == eGDSDateSelectorAttributes.withAlertContentDefaultPadding;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getHasDatePlayback() {
        return this.hasDatePlayback;
    }

    /* renamed from: g */
    public final Function2<InterfaceC3048a, Integer, Unit> m137029g() {
        return this.selectorAlertContent;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getStartDatePlaceholder() {
        return this.startDatePlaceholder;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Boolean.hashCode(this.hasDatePlayback) * 31) + Boolean.hashCode(this.isDateless)) * 31) + Boolean.hashCode(this.isSingle)) * 31) + Boolean.hashCode(this.autoSubmit)) * 31) + this.startDatePlaceholder.hashCode()) * 31) + this.endDatePlaceholder.hashCode()) * 31;
        String str = this.clearButtonLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clearButtonOnClickLabel;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.clearButtonClicked.hashCode()) * 31;
        String str3 = this.submitButtonLabel;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.type.hashCode()) * 31;
        Function2<InterfaceC3048a, Integer, Unit> function2 = this.selectorAlertContent;
        return ((iHashCode4 + (function2 != null ? function2.hashCode() : 0)) * 31) + Boolean.hashCode(this.withAlertContentDefaultPadding);
    }

    /* renamed from: i, reason: from getter */
    public final String getSubmitButtonLabel() {
        return this.submitButtonLabel;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final AbstractC43620d getType() {
        return this.type;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getWithAlertContentDefaultPadding() {
        return this.withAlertContentDefaultPadding;
    }

    /* renamed from: l */
    public final boolean m137034l() {
        return this.selectorAlertContent != null;
    }

    /* renamed from: m */
    public final boolean m137035m() {
        String str = this.submitButtonLabel;
        return !(str == null || str.length() == 0);
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsDateless() {
        return this.isDateless;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsSingle() {
        return this.isSingle;
    }

    @NotNull
    public String toString() {
        return "EGDSDateSelectorAttributes(hasDatePlayback=" + this.hasDatePlayback + ", isDateless=" + this.isDateless + ", isSingle=" + this.isSingle + ", autoSubmit=" + this.autoSubmit + ", startDatePlaceholder=" + this.startDatePlaceholder + ", endDatePlaceholder=" + this.endDatePlaceholder + ", clearButtonLabel=" + this.clearButtonLabel + ", clearButtonOnClickLabel=" + this.clearButtonOnClickLabel + ", clearButtonClicked=" + this.clearButtonClicked + ", submitButtonLabel=" + this.submitButtonLabel + ", type=" + this.type + ", selectorAlertContent=" + this.selectorAlertContent + ", withAlertContentDefaultPadding=" + this.withAlertContentDefaultPadding + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ EGDSDateSelectorAttributes(boolean r16, boolean r17, boolean r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, kotlin.jvm.functions.Function1 r23, java.lang.String r24, lc3.AbstractC43620d r25, kotlin.jvm.functions.Function2 r26, int r27, kotlin.jvm.internal.DefaultConstructorMarker r28) {
        /*
            r15 = this;
            r0 = r27
            r1 = r0 & 1
            r2 = 1
            if (r1 == 0) goto L9
            r4 = r2
            goto Lb
        L9:
            r4 = r16
        Lb:
            r1 = r0 & 2
            r3 = 0
            if (r1 == 0) goto L12
            r5 = r3
            goto L14
        L12:
            r5 = r17
        L14:
            r1 = r0 & 4
            if (r1 == 0) goto L1a
            r6 = r3
            goto L1c
        L1a:
            r6 = r18
        L1c:
            r1 = r0 & 32
            r7 = 0
            if (r1 == 0) goto L23
            r9 = r7
            goto L25
        L23:
            r9 = r21
        L25:
            r1 = r0 & 64
            if (r1 == 0) goto L2b
            r10 = r7
            goto L2d
        L2b:
            r10 = r22
        L2d:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L35
            lc3.a$a r1 = lc3.EGDSDateSelectorAttributes.a.f174681d
            r11 = r1
            goto L37
        L35:
            r11 = r23
        L37:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3d
            r12 = r7
            goto L3f
        L3d:
            r12 = r24
        L3f:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L4a
            lc3.d$c r1 = new lc3.d$c
            r1.<init>(r3, r2, r7)
            r13 = r1
            goto L4c
        L4a:
            r13 = r25
        L4c:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L57
            r14 = r7
            r3 = r15
            r8 = r20
            r7 = r19
            goto L5e
        L57:
            r14 = r26
            r3 = r15
            r7 = r19
            r8 = r20
        L5e:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lc3.EGDSDateSelectorAttributes.<init>(boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, lc3.d, kotlin.jvm.functions.Function2, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EGDSDateSelectorAttributes(boolean z14, boolean z15, boolean z16, @NotNull String startDatePlaceholder, @NotNull String endDatePlaceholder, String str, String str2, @NotNull Function1<? super InterfaceC24583d, Unit> clearButtonClicked, String str3, @NotNull AbstractC43620d type, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        this(z14, z15, z16, false, startDatePlaceholder, endDatePlaceholder, str, str2, clearButtonClicked, str3, type, function2, false);
        Intrinsics.checkNotNullParameter(startDatePlaceholder, "startDatePlaceholder");
        Intrinsics.checkNotNullParameter(endDatePlaceholder, "endDatePlaceholder");
        Intrinsics.checkNotNullParameter(clearButtonClicked, "clearButtonClicked");
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
