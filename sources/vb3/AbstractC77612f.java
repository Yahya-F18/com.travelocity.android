package vb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSBadgeType.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0005\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, m122960d2 = {"Lvb3/f;", "", "<init>", "()V", "Lvb3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvb3/c;", "theme", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvb3/f$a;", "Lvb3/f$b;", "Lvb3/f$c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vb3.f */
/* loaded from: classes7.dex */
public abstract class AbstractC77612f {

    /* compiled from: EGDSBadgeType.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lvb3/f$a;", "Lvb3/f;", "<init>", "()V", "Lvb3/c;", "b", "Lvb3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvb3/c;", "theme", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.f$a */
    public static final class a extends AbstractC77612f {

        /* renamed from: a */
        @NotNull
        public static final a f316525a = new a();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final EnumC77609c theme = EnumC77609c.f316470D;

        public a() {
            super(null);
        }

        @Override // vb3.AbstractC77612f
        @NotNull
        /* renamed from: a */
        public EnumC77609c getTheme() {
            return theme;
        }
    }

    /* compiled from: EGDSBadgeType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lvb3/f$b;", "Lvb3/f;", "Lvb3/g;", "style", "<init>", "(Lvb3/g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvb3/g;", "b", "()Lvb3/g;", "Lvb3/c;", "Lvb3/c;", "()Lvb3/c;", "theme", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.f$b */
    public static final class b extends AbstractC77612f {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC77613g style;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final EnumC77609c theme;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull EnumC77613g style) {
            super(null);
            Intrinsics.checkNotNullParameter(style, "style");
            this.style = style;
            this.theme = EnumC77609c.f316469C;
        }

        @Override // vb3.AbstractC77612f
        @NotNull
        /* renamed from: a, reason: from getter */
        public EnumC77609c getTheme() {
            return this.theme;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC77613g getStyle() {
            return this.style;
        }
    }

    /* compiled from: EGDSBadgeType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lvb3/f$c;", "Lvb3/f;", "Lvb3/g;", "style", "<init>", "(Lvb3/g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvb3/g;", "b", "()Lvb3/g;", "Lvb3/c;", "Lvb3/c;", "()Lvb3/c;", "theme", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.f$c */
    public static final class c extends AbstractC77612f {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC77613g style;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final EnumC77609c theme;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull EnumC77613g style) {
            super(null);
            Intrinsics.checkNotNullParameter(style, "style");
            this.style = style;
            this.theme = EnumC77609c.f316468B;
        }

        @Override // vb3.AbstractC77612f
        @NotNull
        /* renamed from: a, reason: from getter */
        public EnumC77609c getTheme() {
            return this.theme;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC77613g getStyle() {
            return this.style;
        }
    }

    public /* synthetic */ AbstractC77612f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract EnumC77609c getTheme();

    public AbstractC77612f() {
    }
}
