package p166d2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;

/* compiled from: ImeOptions.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001\u001aBO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u001d\u0010\n\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b!\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, m122960d2 = {"Ld2/s;", "", "", "singleLine", "Ld2/x;", "capitalization", "autoCorrect", "Ld2/y;", "keyboardType", "Ld2/r;", "imeAction", "Ld2/k0;", "platformImeOptions", "Le2/e;", "hintLocales", "<init>", "(ZIZIILd2/k0;Le2/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "h", "()Z", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "Le2/e;", "()Le2/e;", "Ld2/k0;", "g", "()Ld2/k0;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.s, reason: from toString */
/* loaded from: classes.dex */
public final class ImeOptions {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    @NotNull
    public static final ImeOptions f72981h = new ImeOptions(false, 0, false, 0, 0, null, null, 127, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean singleLine;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int capitalization;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean autoCorrect;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int keyboardType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int imeAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocaleList hintLocales;

    /* compiled from: ImeOptions.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ld2/s$a;", "", "<init>", "()V", "Ld2/s;", "Default", "Ld2/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ld2/s;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d2.s$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ImeOptions m62172a() {
            return ImeOptions.f72981h;
        }

        public Companion() {
        }
    }

    public /* synthetic */ ImeOptions(boolean z14, int i14, boolean z15, int i15, int i16, C21160k0 c21160k0, LocaleList localeList, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, i14, z15, i15, i16, c21160k0, localeList);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getAutoCorrect() {
        return this.autoCorrect;
    }

    /* renamed from: c, reason: from getter */
    public final int getCapitalization() {
        return this.capitalization;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final LocaleList getHintLocales() {
        return this.hintLocales;
    }

    /* renamed from: e, reason: from getter */
    public final int getImeAction() {
        return this.imeAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImeOptions)) {
            return false;
        }
        ImeOptions imeOptions = (ImeOptions) other;
        if (this.singleLine != imeOptions.singleLine || !C21185x.m62224i(this.capitalization, imeOptions.capitalization) || this.autoCorrect != imeOptions.autoCorrect || !C21187y.m62255n(this.keyboardType, imeOptions.keyboardType) || !C21173r.m62148m(this.imeAction, imeOptions.imeAction)) {
            return false;
        }
        imeOptions.getClass();
        return Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.hintLocales, imeOptions.hintLocales);
    }

    /* renamed from: f, reason: from getter */
    public final int getKeyboardType() {
        return this.keyboardType;
    }

    /* renamed from: g */
    public final C21160k0 m62170g() {
        return null;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getSingleLine() {
        return this.singleLine;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.singleLine) * 31) + C21185x.m62225j(this.capitalization)) * 31) + Boolean.hashCode(this.autoCorrect)) * 31) + C21187y.m62256o(this.keyboardType)) * 31) + C21173r.m62149n(this.imeAction)) * 961) + this.hintLocales.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImeOptions(singleLine=" + this.singleLine + ", capitalization=" + ((Object) C21185x.m62226k(this.capitalization)) + ", autoCorrect=" + this.autoCorrect + ", keyboardType=" + ((Object) C21187y.m62257p(this.keyboardType)) + ", imeAction=" + ((Object) C21173r.m62150o(this.imeAction)) + ", platformImeOptions=" + ((Object) null) + ", hintLocales=" + this.hintLocales + ')';
    }

    public ImeOptions(boolean z14, int i14, boolean z15, int i15, int i16, C21160k0 c21160k0, LocaleList localeList) {
        this.singleLine = z14;
        this.capitalization = i14;
        this.autoCorrect = z15;
        this.keyboardType = i15;
        this.imeAction = i16;
        this.hintLocales = localeList;
    }

    public /* synthetic */ ImeOptions(boolean z14, int i14, boolean z15, int i15, int i16, C21160k0 c21160k0, LocaleList localeList, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this((i17 & 1) != 0 ? false : z14, (i17 & 2) != 0 ? C21185x.INSTANCE.m62229b() : i14, (i17 & 4) != 0 ? true : z15, (i17 & 8) != 0 ? C21187y.INSTANCE.m62266h() : i15, (i17 & 16) != 0 ? C21173r.INSTANCE.m62152a() : i16, (i17 & 32) != 0 ? null : c21160k0, (i17 & 64) != 0 ? LocaleList.INSTANCE.m70126b() : localeList, null);
    }
}
