package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontFamilyResolver.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\rø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m122960d2 = {"Lc2/l0;", "", "Lc2/n;", "fontFamily", "b", "(Lc2/n;)Lc2/n;", "Lc2/d0;", "fontWeight", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/d0;)Lc2/d0;", "Lc2/y;", "fontStyle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)I", "Lc2/z;", "fontSynthesis", "d", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.l0 */
/* loaded from: classes.dex */
public interface InterfaceC7399l0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f38305a;

    /* compiled from: FontFamilyResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lc2/l0$a;", "", "<init>", "()V", "Lc2/l0;", "b", "Lc2/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc2/l0;", "Default", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c2.l0$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f38305a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC7399l0 Default = new C89340a();

        /* compiled from: FontFamilyResolver.kt */
        @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"c2/l0$a$a", "Lc2/l0;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: c2.l0$a$a, reason: collision with other inner class name */
        public static final class C89340a implements InterfaceC7399l0 {
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC7399l0 m31117a() {
            return Default;
        }
    }

    @NotNull
    /* renamed from: a */
    default FontWeight mo31083a(@NotNull FontWeight fontWeight) {
        return fontWeight;
    }

    /* renamed from: b */
    default AbstractC7402n m31114b(AbstractC7402n fontFamily) {
        return fontFamily;
    }

    /* renamed from: c */
    default int m31115c(int fontStyle) {
        return fontStyle;
    }

    /* renamed from: d */
    default int m31116d(int fontSynthesis) {
        return fontSynthesis;
    }
}
