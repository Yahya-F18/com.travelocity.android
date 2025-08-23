package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: RowColumnImpl.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u000b2\u00020\u0001:\u0007\u000b\r\u0010\u0013\u0014\u0015\u0016B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H ¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0006\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/layout/u;", "", "<init>", "()V", "", "size", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/layout/c1;", "placeable", "beforeCrossAxisAlignmentLine", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;Landroidx/compose/ui/layout/c1;I)I", "b", "(Landroidx/compose/ui/layout/c1;)Ljava/lang/Integer;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "isRelative", "d", "e", PhoneLaunchActivity.TAG, "g", "Landroidx/compose/foundation/layout/u$a;", "Landroidx/compose/foundation/layout/u$b;", "Landroidx/compose/foundation/layout/u$d;", "Landroidx/compose/foundation/layout/u$e;", "Landroidx/compose/foundation/layout/u$f;", "Landroidx/compose/foundation/layout/u$g;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.u */
/* loaded from: classes.dex */
public abstract class AbstractC2050u {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC2050u f10297b = b.f10301e;

    /* renamed from: c */
    @NotNull
    public static final AbstractC2050u f10298c = f.f10304e;

    /* renamed from: d */
    @NotNull
    public static final AbstractC2050u f10299d = d.f10302e;

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/layout/u$a;", "Landroidx/compose/foundation/layout/u;", "Landroidx/compose/foundation/layout/e;", "alignmentLineProvider", "<init>", "(Landroidx/compose/foundation/layout/e;)V", "Landroidx/compose/ui/layout/c1;", "placeable", "", "b", "(Landroidx/compose/ui/layout/c1;)Ljava/lang/Integer;", "size", "Ll2/t;", "layoutDirection", "beforeCrossAxisAlignmentLine", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;Landroidx/compose/ui/layout/c1;I)I", "e", "Landroidx/compose/foundation/layout/e;", "getAlignmentLineProvider", "()Landroidx/compose/foundation/layout/e;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "isRelative", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.u$a */
    public static final class a extends AbstractC2050u {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final AbstractC2000e alignmentLineProvider;

        public a(@NotNull AbstractC2000e abstractC2000e) {
            super(null);
            this.alignmentLineProvider = abstractC2000e;
        }

        @Override // androidx.compose.foundation.layout.AbstractC2050u
        /* renamed from: a */
        public int mo7613a(int size, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC3298c1 placeable, int beforeCrossAxisAlignmentLine) {
            int iMo7373a = this.alignmentLineProvider.mo7373a(placeable);
            if (iMo7373a == Integer.MIN_VALUE) {
                return 0;
            }
            int i14 = beforeCrossAxisAlignmentLine - iMo7373a;
            return layoutDirection == EnumC42771t.Rtl ? size - i14 : i14;
        }

        @Override // androidx.compose.foundation.layout.AbstractC2050u
        @NotNull
        /* renamed from: b */
        public Integer mo7614b(@NotNull AbstractC3298c1 placeable) {
            return Integer.valueOf(this.alignmentLineProvider.mo7373a(placeable));
        }

        @Override // androidx.compose.foundation.layout.AbstractC2050u
        /* renamed from: c */
        public boolean mo7615c() {
            return true;
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/foundation/layout/u$b;", "Landroidx/compose/foundation/layout/u;", "<init>", "()V", "", "size", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/layout/c1;", "placeable", "beforeCrossAxisAlignmentLine", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;Landroidx/compose/ui/layout/c1;I)I", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.u$b */
    public static final class b extends AbstractC2050u {

        /* renamed from: e */
        @NotNull
        public static final b f10301e = new b();

        public b() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.AbstractC2050u
        /* renamed from: a */
        public int mo7613a(int size, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC3298c1 placeable, int beforeCrossAxisAlignmentLine) {
            return size / 2;
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/foundation/layout/u$c;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/e;", "alignmentLineProvider", "Landroidx/compose/foundation/layout/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/e;)Landroidx/compose/foundation/layout/u;", "Landroidx/compose/ui/c$c;", "vertical", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/c$c;)Landroidx/compose/foundation/layout/u;", "Landroidx/compose/ui/c$b;", "horizontal", "b", "(Landroidx/compose/ui/c$b;)Landroidx/compose/foundation/layout/u;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.u$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC2050u m7616a(@NotNull AbstractC2000e alignmentLineProvider) {
            return new a(alignmentLineProvider);
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC2050u m7617b(@NotNull InterfaceC3070c.b horizontal) {
            return new HorizontalCrossAxisAlignment(horizontal);
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC2050u m7618c(@NotNull InterfaceC3070c.c vertical) {
            return new VerticalCrossAxisAlignment(vertical);
        }

        public Companion() {
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/foundation/layout/u$d;", "Landroidx/compose/foundation/layout/u;", "<init>", "()V", "", "size", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/layout/c1;", "placeable", "beforeCrossAxisAlignmentLine", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;Landroidx/compose/ui/layout/c1;I)I", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.u$d */
    public static final class d extends AbstractC2050u {

        /* renamed from: e */
        @NotNull
        public static final d f10302e = new d();

        public d() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.AbstractC2050u
        /* renamed from: a */
        public int mo7613a(int size, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC3298c1 placeable, int beforeCrossAxisAlignmentLine) {
            if (layoutDirection == EnumC42771t.Ltr) {
                return size;
            }
            return 0;
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/layout/u$e;", "Landroidx/compose/foundation/layout/u;", "Landroidx/compose/ui/c$b;", "horizontal", "<init>", "(Landroidx/compose/ui/c$b;)V", "", "size", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/layout/c1;", "placeable", "beforeCrossAxisAlignmentLine", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;Landroidx/compose/ui/layout/c1;I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Landroidx/compose/ui/c$b;", "getHorizontal", "()Landroidx/compose/ui/c$b;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.u$e, reason: from toString */
    public static final /* data */ class HorizontalCrossAxisAlignment extends AbstractC2050u {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC3070c.b horizontal;

        public HorizontalCrossAxisAlignment(@NotNull InterfaceC3070c.b bVar) {
            super(null);
            this.horizontal = bVar;
        }

        @Override // androidx.compose.foundation.layout.AbstractC2050u
        /* renamed from: a */
        public int mo7613a(int size, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC3298c1 placeable, int beforeCrossAxisAlignmentLine) {
            return this.horizontal.mo12813a(0, size, layoutDirection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HorizontalCrossAxisAlignment) && Intrinsics.m123810e(this.horizontal, ((HorizontalCrossAxisAlignment) other).horizontal);
        }

        public int hashCode() {
            return this.horizontal.hashCode();
        }

        @NotNull
        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.horizontal + ')';
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/foundation/layout/u$f;", "Landroidx/compose/foundation/layout/u;", "<init>", "()V", "", "size", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/layout/c1;", "placeable", "beforeCrossAxisAlignmentLine", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;Landroidx/compose/ui/layout/c1;I)I", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.u$f */
    public static final class f extends AbstractC2050u {

        /* renamed from: e */
        @NotNull
        public static final f f10304e = new f();

        public f() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.AbstractC2050u
        /* renamed from: a */
        public int mo7613a(int size, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC3298c1 placeable, int beforeCrossAxisAlignmentLine) {
            if (layoutDirection == EnumC42771t.Ltr) {
                return 0;
            }
            return size;
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/layout/u$g;", "Landroidx/compose/foundation/layout/u;", "Landroidx/compose/ui/c$c;", "vertical", "<init>", "(Landroidx/compose/ui/c$c;)V", "", "size", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/layout/c1;", "placeable", "beforeCrossAxisAlignmentLine", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;Landroidx/compose/ui/layout/c1;I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Landroidx/compose/ui/c$c;", "getVertical", "()Landroidx/compose/ui/c$c;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.u$g, reason: from toString */
    public static final /* data */ class VerticalCrossAxisAlignment extends AbstractC2050u {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC3070c.c vertical;

        public VerticalCrossAxisAlignment(@NotNull InterfaceC3070c.c cVar) {
            super(null);
            this.vertical = cVar;
        }

        @Override // androidx.compose.foundation.layout.AbstractC2050u
        /* renamed from: a */
        public int mo7613a(int size, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC3298c1 placeable, int beforeCrossAxisAlignmentLine) {
            return this.vertical.mo12814a(0, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VerticalCrossAxisAlignment) && Intrinsics.m123810e(this.vertical, ((VerticalCrossAxisAlignment) other).vertical);
        }

        public int hashCode() {
            return this.vertical.hashCode();
        }

        @NotNull
        public String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.vertical + ')';
        }
    }

    public /* synthetic */ AbstractC2050u(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract int mo7613a(int size, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC3298c1 placeable, int beforeCrossAxisAlignmentLine);

    /* renamed from: b */
    public Integer mo7614b(@NotNull AbstractC3298c1 placeable) {
        return null;
    }

    /* renamed from: c */
    public boolean mo7615c() {
        return false;
    }

    public AbstractC2050u() {
    }
}
