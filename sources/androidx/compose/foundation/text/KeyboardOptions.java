package androidx.compose.foundation.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21160k0;
import p166d2.C21173r;
import p166d2.C21185x;
import p166d2.C21187y;
import p166d2.ImeOptions;
import p197e2.LocaleList;

/* compiled from: KeyboardOptions.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b \b\u0007\u0018\u0000 '2\u00020\u0001:\u0001 BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010\u001aR\u001d\u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u00100R\u001a\u00102\u001a\u00020\u00028BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b(\u0010\u001aR\u001a\u00104\u001a\u00020\u00068BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b3\u0010\u001aR\u0014\u00105\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010/R\u0014\u00107\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00100R\u001a\u00108\u001a\u00020\b8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b,\u0010\u001aR\u0014\u0010:\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u00100\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, m122960d2 = {"Landroidx/compose/foundation/text/x;", "", "Ld2/x;", "capitalization", "", "autoCorrectEnabled", "Ld2/y;", "keyboardType", "Ld2/r;", "imeAction", "Ld2/k0;", "platformImeOptions", "showKeyboardOnFocus", "Le2/e;", "hintLocales", "<init>", "(ILjava/lang/Boolean;IILd2/k0;Ljava/lang/Boolean;Le2/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "singleLine", "Ld2/s;", "k", "(Z)Ld2/s;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "(Landroidx/compose/foundation/text/x;)Landroidx/compose/foundation/text/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getCapitalization-IUNYP9k", "Ljava/lang/Boolean;", "getAutoCorrectEnabled", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "getImeAction-eUduSuo", "e", "getShowKeyboardOnFocus", PhoneLaunchActivity.TAG, "Le2/e;", "getHintLocales", "()Le2/e;", "()Z", "autoCorrectOrDefault", "capitalizationOrDefault", "h", "keyboardTypeOrDefault", "hintLocalesOrDefault", "j", "isCompletelyUnspecified", "imeActionOrDefault", "i", "showKeyboardOnFocusOrDefault", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.x, reason: from toString */
/* loaded from: classes.dex */
public final class KeyboardOptions {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    @NotNull
    public static final KeyboardOptions f13713h = new KeyboardOptions(0, null, 0, 0, null, null, null, 127, null);

    /* renamed from: i */
    @NotNull
    public static final KeyboardOptions f13714i = new KeyboardOptions(0, Boolean.FALSE, C21187y.INSTANCE.m62264f(), 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 121, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int capitalization;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean autoCorrectEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int keyboardType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int imeAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean showKeyboardOnFocus;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LocaleList hintLocales;

    /* compiled from: KeyboardOptions.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/text/x$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/x;", "Default", "Landroidx/compose/foundation/text/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/foundation/text/x;", "getDefault$annotations", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.x$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KeyboardOptions m10446a() {
            return KeyboardOptions.f13713h;
        }

        public Companion() {
        }
    }

    public /* synthetic */ KeyboardOptions(int i14, Boolean bool, int i15, int i16, C21160k0 c21160k0, Boolean bool2, LocaleList localeList, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, bool, i15, i16, c21160k0, bool2, localeList);
    }

    @NotNull
    /* renamed from: b */
    public final KeyboardOptions m10436b(KeyboardOptions other) {
        if (other == null || other.m10444j() || Intrinsics.m123810e(other, this)) {
            return this;
        }
        if (m10444j()) {
            return other;
        }
        C21185x c21185xM62221f = C21185x.m62221f(this.capitalization);
        if (C21185x.m62224i(c21185xM62221f.getValue(), C21185x.INSTANCE.m62231d())) {
            c21185xM62221f = null;
        }
        int value = c21185xM62221f != null ? c21185xM62221f.getValue() : other.capitalization;
        Boolean bool = this.autoCorrectEnabled;
        if (bool == null) {
            bool = other.autoCorrectEnabled;
        }
        Boolean bool2 = bool;
        C21187y c21187yM62252k = C21187y.m62252k(this.keyboardType);
        if (C21187y.m62255n(c21187yM62252k.getValue(), C21187y.INSTANCE.m62267i())) {
            c21187yM62252k = null;
        }
        int value2 = c21187yM62252k != null ? c21187yM62252k.getValue() : other.keyboardType;
        C21173r c21173rM62145j = C21173r.m62145j(this.imeAction);
        C21173r c21173r = C21173r.m62148m(c21173rM62145j.getValue(), C21173r.INSTANCE.m62160i()) ? null : c21173rM62145j;
        int value3 = c21173r != null ? c21173r.getValue() : other.imeAction;
        Boolean bool3 = this.showKeyboardOnFocus;
        if (bool3 == null) {
            bool3 = other.showKeyboardOnFocus;
        }
        Boolean bool4 = bool3;
        LocaleList localeList = this.hintLocales;
        if (localeList == null) {
            localeList = other.hintLocales;
        }
        return new KeyboardOptions(value, bool2, value2, value3, null, bool4, localeList, null);
    }

    /* renamed from: c */
    public final boolean m10437c() {
        Boolean bool = this.autoCorrectEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* renamed from: d */
    public final int m10438d() {
        C21185x c21185xM62221f = C21185x.m62221f(this.capitalization);
        int value = c21185xM62221f.getValue();
        C21185x.Companion companion = C21185x.INSTANCE;
        if (C21185x.m62224i(value, companion.m62231d())) {
            c21185xM62221f = null;
        }
        return c21185xM62221f != null ? c21185xM62221f.getValue() : companion.m62229b();
    }

    /* renamed from: e */
    public final LocaleList m10439e() {
        LocaleList localeList = this.hintLocales;
        return localeList == null ? LocaleList.INSTANCE.m70126b() : localeList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyboardOptions)) {
            return false;
        }
        KeyboardOptions keyboardOptions = (KeyboardOptions) other;
        if (!C21185x.m62224i(this.capitalization, keyboardOptions.capitalization) || !Intrinsics.m123810e(this.autoCorrectEnabled, keyboardOptions.autoCorrectEnabled) || !C21187y.m62255n(this.keyboardType, keyboardOptions.keyboardType) || !C21173r.m62148m(this.imeAction, keyboardOptions.imeAction)) {
            return false;
        }
        keyboardOptions.getClass();
        return Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.showKeyboardOnFocus, keyboardOptions.showKeyboardOnFocus) && Intrinsics.m123810e(this.hintLocales, keyboardOptions.hintLocales);
    }

    /* renamed from: f */
    public final int m10440f() {
        C21173r c21173rM62145j = C21173r.m62145j(this.imeAction);
        int value = c21173rM62145j.getValue();
        C21173r.Companion companion = C21173r.INSTANCE;
        if (C21173r.m62148m(value, companion.m62160i())) {
            c21173rM62145j = null;
        }
        return c21173rM62145j != null ? c21173rM62145j.getValue() : companion.m62152a();
    }

    /* renamed from: g, reason: from getter */
    public final int getKeyboardType() {
        return this.keyboardType;
    }

    /* renamed from: h */
    public final int m10442h() {
        C21187y c21187yM62252k = C21187y.m62252k(this.keyboardType);
        int value = c21187yM62252k.getValue();
        C21187y.Companion companion = C21187y.INSTANCE;
        if (C21187y.m62255n(value, companion.m62267i())) {
            c21187yM62252k = null;
        }
        return c21187yM62252k != null ? c21187yM62252k.getValue() : companion.m62266h();
    }

    public int hashCode() {
        int iM62225j = C21185x.m62225j(this.capitalization) * 31;
        Boolean bool = this.autoCorrectEnabled;
        int iHashCode = (((((iM62225j + (bool != null ? bool.hashCode() : 0)) * 31) + C21187y.m62256o(this.keyboardType)) * 31) + C21173r.m62149n(this.imeAction)) * 961;
        Boolean bool2 = this.showKeyboardOnFocus;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        LocaleList localeList = this.hintLocales;
        return iHashCode2 + (localeList != null ? localeList.hashCode() : 0);
    }

    /* renamed from: i */
    public final boolean m10443i() {
        Boolean bool = this.showKeyboardOnFocus;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* renamed from: j */
    public final boolean m10444j() {
        return C21185x.m62224i(this.capitalization, C21185x.INSTANCE.m62231d()) && this.autoCorrectEnabled == null && C21187y.m62255n(this.keyboardType, C21187y.INSTANCE.m62267i()) && C21173r.m62148m(this.imeAction, C21173r.INSTANCE.m62160i()) && this.showKeyboardOnFocus == null && this.hintLocales == null;
    }

    @NotNull
    /* renamed from: k */
    public final ImeOptions m10445k(boolean singleLine) {
        return new ImeOptions(singleLine, m10438d(), m10437c(), m10442h(), m10440f(), null, m10439e(), null);
    }

    @NotNull
    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) C21185x.m62226k(this.capitalization)) + ", autoCorrectEnabled=" + this.autoCorrectEnabled + ", keyboardType=" + ((Object) C21187y.m62257p(this.keyboardType)) + ", imeAction=" + ((Object) C21173r.m62150o(this.imeAction)) + ", platformImeOptions=" + ((Object) null) + "showKeyboardOnFocus=" + this.showKeyboardOnFocus + ", hintLocales=" + this.hintLocales + ')';
    }

    public KeyboardOptions(int i14, Boolean bool, int i15, int i16, C21160k0 c21160k0, Boolean bool2, LocaleList localeList) {
        this.capitalization = i14;
        this.autoCorrectEnabled = bool;
        this.keyboardType = i15;
        this.imeAction = i16;
        this.showKeyboardOnFocus = bool2;
        this.hintLocales = localeList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyboardOptions(int i14, Boolean bool, int i15, int i16, C21160k0 c21160k0, Boolean bool2, LocaleList localeList, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        int iM62231d = (i17 & 1) != 0 ? C21185x.INSTANCE.m62231d() : i14;
        Boolean bool3 = (i17 & 2) != 0 ? null : bool;
        int iM62267i = (i17 & 4) != 0 ? C21187y.INSTANCE.m62267i() : i15;
        int iM62160i = (i17 & 8) != 0 ? C21173r.INSTANCE.m62160i() : i16;
        C21160k0 c21160k02 = (i17 & 16) != 0 ? null : c21160k0;
        Boolean bool4 = (i17 & 32) != 0 ? null : bool2;
        this(iM62231d, bool3, iM62267i, iM62160i, c21160k02, bool4, (i17 & 64) == 0 ? localeList : null, null);
    }
}
