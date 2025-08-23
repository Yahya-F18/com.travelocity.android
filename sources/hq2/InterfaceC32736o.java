package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iq2.EnumC35389v;
import iq2.EnumC35392w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSearchFormSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lhq2/o;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lhq2/o$a;", "Lhq2/o$b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.o */
/* loaded from: classes2.dex */
public interface InterfaceC32736o {

    /* compiled from: LodgingSearchFormSignals.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhq2/o$a;", "Lhq2/o;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.o$a */
    public static final /* data */ class a implements InterfaceC32736o {

        /* renamed from: a */
        @NotNull
        public static final a f123161a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -267064885;
        }

        @NotNull
        public String toString() {
            return "ResetForm";
        }
    }

    /* compiled from: LodgingSearchFormSignals.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lhq2/o$b;", "Lhq2/o;", "Liq2/w;", "screen", "Liq2/v;", "action", "<init>", "(Liq2/w;Liq2/v;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liq2/w;", "b", "()Liq2/w;", "Liq2/v;", "()Liq2/v;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.o$b */
    public static final class b implements InterfaceC32736o {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC35392w screen;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final EnumC35389v action;

        public b(@NotNull EnumC35392w screen, @NotNull EnumC35389v action) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            Intrinsics.checkNotNullParameter(action, "action");
            this.screen = screen;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC35389v getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC35392w getScreen() {
            return this.screen;
        }

        public /* synthetic */ b(EnumC35392w enumC35392w, EnumC35389v enumC35389v, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(enumC35392w, (i14 & 2) != 0 ? EnumC35389v.f135192e : enumC35389v);
        }
    }
}
