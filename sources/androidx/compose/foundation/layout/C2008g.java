package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: Arrangement.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b'\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005215\u001c B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001e\u0010\u001bJ/\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001f\u0010\u001bJ/\u0010 \u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b \u0010\u001bJ/\u0010!\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b!\u0010\u001bR \u0010'\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010\u0003\u001a\u0004\b$\u0010%R \u0010*\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010#\u0012\u0004\b)\u0010\u0003\u001a\u0004\b(\u0010%R \u00100\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u0010\u0003\u001a\u0004\b-\u0010.R \u00104\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010,\u0012\u0004\b3\u0010\u0003\u001a\u0004\b2\u0010.R \u00109\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00106\u0012\u0004\b8\u0010\u0003\u001a\u0004\b\"\u00107R \u0010;\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u00106\u0012\u0004\b:\u0010\u0003\u001a\u0004\b5\u00107R \u0010=\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u00106\u0012\u0004\b<\u0010\u0003\u001a\u0004\b1\u00107R \u0010?\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u00106\u0012\u0004\b>\u0010\u0003\u001a\u0004\b+\u00107\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006@"}, m122960d2 = {"Landroidx/compose/foundation/layout/g;", "", "<init>", "()V", "Ll2/h;", LayoutFlexElement.JSON_PROPERTY_SPACE, "Landroidx/compose/foundation/layout/g$f;", "o", "(F)Landroidx/compose/foundation/layout/g$f;", "Landroidx/compose/ui/c$b;", "alignment", "Landroidx/compose/foundation/layout/g$e;", "p", "(FLandroidx/compose/ui/c$b;)Landroidx/compose/foundation/layout/g$e;", "Landroidx/compose/ui/c$c;", "Landroidx/compose/foundation/layout/g$m;", "q", "(FLandroidx/compose/ui/c$c;)Landroidx/compose/foundation/layout/g$m;", "", "totalSize", "", "size", "outPosition", "", "reverseInput", "", "k", "(I[I[IZ)V", "j", "([I[IZ)V", "i", "n", "m", "l", "b", "Landroidx/compose/foundation/layout/g$e;", "g", "()Landroidx/compose/foundation/layout/g$e;", "getStart$annotations", "Start", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getEnd$annotations", "End", "d", "Landroidx/compose/foundation/layout/g$m;", "h", "()Landroidx/compose/foundation/layout/g$m;", "getTop$annotations", "Top", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getBottom$annotations", "Bottom", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/layout/g$f;", "()Landroidx/compose/foundation/layout/g$f;", "getCenter$annotations", "Center", "getSpaceEvenly$annotations", "SpaceEvenly", "getSpaceBetween$annotations", "SpaceBetween", "getSpaceAround$annotations", "SpaceAround", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.g */
/* loaded from: classes.dex */
public final class C2008g {

    /* renamed from: a */
    @NotNull
    public static final C2008g f10113a = new C2008g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final e Start = new k();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final e End = new d();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final m Top = new l();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final m Bottom = new b();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final f Center = new c();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final f SpaceEvenly = new i();

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final f SpaceBetween = new h();

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final f SpaceAround = new g();

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\n\u0010\fR \u0010\u0012\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0010\u0010\fR \u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u000f\u0010\fR \u0010\u0017\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0013\u0010\fR \u0010\u001b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u000b\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\fR \u0010\u001f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m122960d2 = {"Landroidx/compose/foundation/layout/g$a;", "", "<init>", "()V", "Ll2/h;", LayoutFlexElement.JSON_PROPERTY_SPACE, "Landroidx/compose/foundation/layout/g$f;", "e", "(F)Landroidx/compose/foundation/layout/g$f;", "Landroidx/compose/foundation/layout/g$e;", "b", "Landroidx/compose/foundation/layout/g$e;", "()Landroidx/compose/foundation/layout/g$e;", "getLeft$annotations", "Left", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getCenter$annotations", "Center", "d", "getRight$annotations", "Right", "getSpaceBetween$annotations", "SpaceBetween", PhoneLaunchActivity.TAG, "getSpaceEvenly", "getSpaceEvenly$annotations", "SpaceEvenly", "g", "getSpaceAround", "getSpaceAround$annotations", "SpaceAround", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f10122a = new a();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final e Left = new b();

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final e Center = new C89088a();

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final e Right = new c();

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final e SpaceBetween = new e();

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final e SpaceEvenly = new f();

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final e SpaceAround = new d();

        /* compiled from: Arrangement.kt */
        @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/layout/g$a$a", "Landroidx/compose/foundation/layout/g$e;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.layout.g$a$a, reason: collision with other inner class name */
        public static final class C89088a implements e {
            @Override // androidx.compose.foundation.layout.C2008g.e
            /* renamed from: b */
            public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
                C2008g.f10113a.m7428i(i14, iArr, iArr2, false);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#Center";
            }
        }

        /* compiled from: Arrangement.kt */
        @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/layout/g$a$b", "Landroidx/compose/foundation/layout/g$e;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.layout.g$a$b */
        public static final class b implements e {
            @Override // androidx.compose.foundation.layout.C2008g.e
            /* renamed from: b */
            public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
                C2008g.f10113a.m7429j(iArr, iArr2, false);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#Left";
            }
        }

        /* compiled from: Arrangement.kt */
        @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/layout/g$a$c", "Landroidx/compose/foundation/layout/g$e;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.layout.g$a$c */
        public static final class c implements e {
            @Override // androidx.compose.foundation.layout.C2008g.e
            /* renamed from: b */
            public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
                C2008g.f10113a.m7430k(i14, iArr, iArr2, false);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#Right";
            }
        }

        /* compiled from: Arrangement.kt */
        @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/layout/g$a$d", "Landroidx/compose/foundation/layout/g$e;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.layout.g$a$d */
        public static final class d implements e {
            @Override // androidx.compose.foundation.layout.C2008g.e
            /* renamed from: b */
            public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
                C2008g.f10113a.m7431l(i14, iArr, iArr2, false);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#SpaceAround";
            }
        }

        /* compiled from: Arrangement.kt */
        @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/layout/g$a$e", "Landroidx/compose/foundation/layout/g$e;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.layout.g$a$e */
        public static final class e implements e {
            @Override // androidx.compose.foundation.layout.C2008g.e
            /* renamed from: b */
            public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
                C2008g.f10113a.m7432m(i14, iArr, iArr2, false);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#SpaceBetween";
            }
        }

        /* compiled from: Arrangement.kt */
        @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/layout/g$a$f", "Landroidx/compose/foundation/layout/g$e;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.layout.g$a$f */
        public static final class f implements e {
            @Override // androidx.compose.foundation.layout.C2008g.e
            /* renamed from: b */
            public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
                C2008g.f10113a.m7433n(i14, iArr, iArr2, false);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#SpaceEvenly";
            }
        }

        @NotNull
        /* renamed from: a */
        public final e m7437a() {
            return Center;
        }

        @NotNull
        /* renamed from: b */
        public final e m7438b() {
            return Left;
        }

        @NotNull
        /* renamed from: c */
        public final e m7439c() {
            return Right;
        }

        @NotNull
        /* renamed from: d */
        public final e m7440d() {
            return SpaceBetween;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: e */
        public final f m7441e(float space) {
            return new j(space, false, null, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"androidx/compose/foundation/layout/g$b", "Landroidx/compose/foundation/layout/g$m;", "Ll2/d;", "", "totalSize", "", "sizes", "outPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.g$b */
    public static final class b implements m {
        @Override // androidx.compose.foundation.layout.C2008g.m
        /* renamed from: c */
        public void mo7443c(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull int[] iArr2) {
            C2008g.f10113a.m7430k(i14, iArr, iArr2, false);
        }

        @NotNull
        public String toString() {
            return "Arrangement#Bottom";
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"androidx/compose/foundation/layout/g$c", "Landroidx/compose/foundation/layout/g$f;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "spacing", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$c */
    public static final class c implements f {

        /* renamed from: a, reason: from kotlin metadata */
        public final float spacing = C42759h.m134762p(0);

        @Override // androidx.compose.foundation.layout.C2008g.e, androidx.compose.foundation.layout.C2008g.m
        /* renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.C2008g.e
        /* renamed from: b */
        public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
            if (enumC42771t == EnumC42771t.Ltr) {
                C2008g.f10113a.m7428i(i14, iArr, iArr2, false);
            } else {
                C2008g.f10113a.m7428i(i14, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.C2008g.m
        /* renamed from: c */
        public void mo7443c(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull int[] iArr2) {
            C2008g.f10113a.m7428i(i14, iArr, iArr2, false);
        }

        @NotNull
        public String toString() {
            return "Arrangement#Center";
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/layout/g$d", "Landroidx/compose/foundation/layout/g$e;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.g$d */
    public static final class d implements e {
        @Override // androidx.compose.foundation.layout.C2008g.e
        /* renamed from: b */
        public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
            if (enumC42771t == EnumC42771t.Ltr) {
                C2008g.f10113a.m7430k(i14, iArr, iArr2, false);
            } else {
                C2008g.f10113a.m7429j(iArr, iArr2, true);
            }
        }

        @NotNull
        public String toString() {
            return "Arrangement#End";
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\r8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/g$e;", "", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "spacing", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$e */
    public interface e {
        /* renamed from: a */
        default float getSpacing() {
            return C42759h.m134762p(0);
        }

        /* renamed from: b */
        void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2);
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u00012\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/g$f;", "Landroidx/compose/foundation/layout/g$e;", "Landroidx/compose/foundation/layout/g$m;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$f */
    public interface f extends e, m {
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"androidx/compose/foundation/layout/g$g", "Landroidx/compose/foundation/layout/g$f;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "spacing", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$g */
    public static final class g implements f {

        /* renamed from: a, reason: from kotlin metadata */
        public final float spacing = C42759h.m134762p(0);

        @Override // androidx.compose.foundation.layout.C2008g.e, androidx.compose.foundation.layout.C2008g.m
        /* renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.C2008g.e
        /* renamed from: b */
        public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
            if (enumC42771t == EnumC42771t.Ltr) {
                C2008g.f10113a.m7431l(i14, iArr, iArr2, false);
            } else {
                C2008g.f10113a.m7431l(i14, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.C2008g.m
        /* renamed from: c */
        public void mo7443c(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull int[] iArr2) {
            C2008g.f10113a.m7431l(i14, iArr, iArr2, false);
        }

        @NotNull
        public String toString() {
            return "Arrangement#SpaceAround";
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"androidx/compose/foundation/layout/g$h", "Landroidx/compose/foundation/layout/g$f;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "spacing", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$h */
    public static final class h implements f {

        /* renamed from: a, reason: from kotlin metadata */
        public final float spacing = C42759h.m134762p(0);

        @Override // androidx.compose.foundation.layout.C2008g.e, androidx.compose.foundation.layout.C2008g.m
        /* renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.C2008g.e
        /* renamed from: b */
        public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
            if (enumC42771t == EnumC42771t.Ltr) {
                C2008g.f10113a.m7432m(i14, iArr, iArr2, false);
            } else {
                C2008g.f10113a.m7432m(i14, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.C2008g.m
        /* renamed from: c */
        public void mo7443c(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull int[] iArr2) {
            C2008g.f10113a.m7432m(i14, iArr, iArr2, false);
        }

        @NotNull
        public String toString() {
            return "Arrangement#SpaceBetween";
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"androidx/compose/foundation/layout/g$i", "Landroidx/compose/foundation/layout/g$f;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "spacing", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$i */
    public static final class i implements f {

        /* renamed from: a, reason: from kotlin metadata */
        public final float spacing = C42759h.m134762p(0);

        @Override // androidx.compose.foundation.layout.C2008g.e, androidx.compose.foundation.layout.C2008g.m
        /* renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.C2008g.e
        /* renamed from: b */
        public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
            if (enumC42771t == EnumC42771t.Ltr) {
                C2008g.f10113a.m7433n(i14, iArr, iArr2, false);
            } else {
                C2008g.f10113a.m7433n(i14, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.C2008g.m
        /* renamed from: c */
        public void mo7443c(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull int[] iArr2) {
            C2008g.f10113a.m7433n(i14, iArr, iArr2, false);
        }

        @NotNull
        public String toString() {
            return "Arrangement#SpaceEvenly";
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u0012*\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u00020\u0012*\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b%\u0010&R+\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010)R \u0010+\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b \u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006,"}, m122960d2 = {"Landroidx/compose/foundation/layout/g$j;", "Landroidx/compose/foundation/layout/g$f;", "Ll2/h;", LayoutFlexElement.JSON_PROPERTY_SPACE, "", "rtlMirror", "Lkotlin/Function2;", "", "Ll2/t;", "alignment", "<init>", "(FZLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/d;", "totalSize", "", "sizes", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "getSpace-D9Ej5fM", "()F", "Z", "getRtlMirror", "()Z", "Lkotlin/jvm/functions/Function2;", "getAlignment", "()Lkotlin/jvm/functions/Function2;", "d", "spacing", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$j */
    public static final /* data */ class j implements f {

        /* renamed from: a, reason: from kotlin metadata */
        public final float space;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean rtlMirror;

        /* renamed from: c, reason: from kotlin metadata */
        public final Function2<Integer, EnumC42771t, Integer> alignment;

        /* renamed from: d, reason: from kotlin metadata */
        public final float spacing;

        public /* synthetic */ j(float f14, boolean z14, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f14, z14, function2);
        }

        @Override // androidx.compose.foundation.layout.C2008g.e, androidx.compose.foundation.layout.C2008g.m
        /* renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.C2008g.e
        /* renamed from: b */
        public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
            int i15;
            int iMin;
            if (iArr.length == 0) {
                return;
            }
            int iMo6757S0 = interfaceC42755d.mo6757S0(this.space);
            boolean z14 = this.rtlMirror && enumC42771t == EnumC42771t.Rtl;
            C2008g c2008g = C2008g.f10113a;
            if (z14) {
                i15 = 0;
                iMin = 0;
                for (int length = iArr.length - 1; -1 < length; length--) {
                    int i16 = iArr[length];
                    int iMin2 = Math.min(i15, i14 - i16);
                    iArr2[length] = iMin2;
                    iMin = Math.min(iMo6757S0, (i14 - iMin2) - i16);
                    i15 = iArr2[length] + i16 + iMin;
                }
            } else {
                int length2 = iArr.length;
                int i17 = 0;
                i15 = 0;
                iMin = 0;
                int i18 = 0;
                while (i17 < length2) {
                    int i19 = iArr[i17];
                    int iMin3 = Math.min(i15, i14 - i19);
                    iArr2[i18] = iMin3;
                    int iMin4 = Math.min(iMo6757S0, (i14 - iMin3) - i19);
                    int i24 = iArr2[i18] + i19 + iMin4;
                    i17++;
                    iMin = iMin4;
                    i15 = i24;
                    i18++;
                }
            }
            int i25 = i15 - iMin;
            Function2<Integer, EnumC42771t, Integer> function2 = this.alignment;
            if (function2 == null || i25 >= i14) {
                return;
            }
            int iIntValue = function2.invoke(Integer.valueOf(i14 - i25), enumC42771t).intValue();
            int length3 = iArr2.length;
            for (int i26 = 0; i26 < length3; i26++) {
                iArr2[i26] = iArr2[i26] + iIntValue;
            }
        }

        @Override // androidx.compose.foundation.layout.C2008g.m
        /* renamed from: c */
        public void mo7443c(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull int[] iArr2) {
            mo7442b(interfaceC42755d, i14, iArr, EnumC42771t.Ltr, iArr2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof j)) {
                return false;
            }
            j jVar = (j) other;
            return C42759h.m134764r(this.space, jVar.space) && this.rtlMirror == jVar.rtlMirror && Intrinsics.m123810e(this.alignment, jVar.alignment);
        }

        public int hashCode() {
            int iM134765t = ((C42759h.m134765t(this.space) * 31) + Boolean.hashCode(this.rtlMirror)) * 31;
            Function2<Integer, EnumC42771t, Integer> function2 = this.alignment;
            return iM134765t + (function2 == null ? 0 : function2.hashCode());
        }

        @NotNull
        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.rtlMirror ? "" : "Absolute");
            sb4.append("Arrangement#spacedAligned(");
            sb4.append((Object) C42759h.m134766u(this.space));
            sb4.append(", ");
            sb4.append(this.alignment);
            sb4.append(')');
            return sb4.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public j(float f14, boolean z14, Function2<? super Integer, ? super EnumC42771t, Integer> function2) {
            this.space = f14;
            this.rtlMirror = z14;
            this.alignment = function2;
            this.spacing = f14;
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/layout/g$k", "Landroidx/compose/foundation/layout/g$e;", "Ll2/d;", "", "totalSize", "", "sizes", "Ll2/t;", "layoutDirection", "outPositions", "", "b", "(Ll2/d;I[ILl2/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.g$k */
    public static final class k implements e {
        @Override // androidx.compose.foundation.layout.C2008g.e
        /* renamed from: b */
        public void mo7442b(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull EnumC42771t enumC42771t, @NotNull int[] iArr2) {
            if (enumC42771t == EnumC42771t.Ltr) {
                C2008g.f10113a.m7429j(iArr, iArr2, false);
            } else {
                C2008g.f10113a.m7430k(i14, iArr, iArr2, true);
            }
        }

        @NotNull
        public String toString() {
            return "Arrangement#Start";
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"androidx/compose/foundation/layout/g$l", "Landroidx/compose/foundation/layout/g$m;", "Ll2/d;", "", "totalSize", "", "sizes", "outPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.g$l */
    public static final class l implements m {
        @Override // androidx.compose.foundation.layout.C2008g.m
        /* renamed from: c */
        public void mo7443c(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull int[] iArr2) {
            C2008g.f10113a.m7429j(iArr, iArr2, false);
        }

        @NotNull
        public String toString() {
            return "Arrangement#Top";
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/g$m;", "", "Ll2/d;", "", "totalSize", "", "sizes", "outPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "spacing", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.g$m */
    public interface m {
        /* renamed from: a */
        default float getSpacing() {
            return C42759h.m134762p(0);
        }

        /* renamed from: c */
        void mo7443c(@NotNull InterfaceC42755d interfaceC42755d, int i14, @NotNull int[] iArr, @NotNull int[] iArr2);
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "size", "Ll2/t;", "layoutDirection", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.g$n */
    public static final class n extends Lambda implements Function2<Integer, EnumC42771t, Integer> {

        /* renamed from: d */
        public static final n f10137d = new n();

        public n() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7445a(int i14, @NotNull EnumC42771t enumC42771t) {
            return Integer.valueOf(InterfaceC3070c.INSTANCE.m12808k().mo12813a(0, i14, enumC42771t));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, EnumC42771t enumC42771t) {
            return m7445a(num.intValue(), enumC42771t);
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "size", "Ll2/t;", "layoutDirection", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.g$o */
    public static final class o extends Lambda implements Function2<Integer, EnumC42771t, Integer> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3070c.b f10138d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(InterfaceC3070c.b bVar) {
            super(2);
            this.f10138d = bVar;
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7446a(int i14, @NotNull EnumC42771t enumC42771t) {
            return Integer.valueOf(this.f10138d.mo12813a(0, i14, enumC42771t));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, EnumC42771t enumC42771t) {
            return m7446a(num.intValue(), enumC42771t);
        }
    }

    /* compiled from: Arrangement.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "size", "Ll2/t;", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILl2/t;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.g$p */
    public static final class p extends Lambda implements Function2<Integer, EnumC42771t, Integer> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3070c.c f10139d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(InterfaceC3070c.c cVar) {
            super(2);
            this.f10139d = cVar;
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7447a(int i14, @NotNull EnumC42771t enumC42771t) {
            return Integer.valueOf(this.f10139d.mo12814a(0, i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, EnumC42771t enumC42771t) {
            return m7447a(num.intValue(), enumC42771t);
        }
    }

    @NotNull
    /* renamed from: a */
    public final m m7420a() {
        return Bottom;
    }

    @NotNull
    /* renamed from: b */
    public final f m7421b() {
        return Center;
    }

    @NotNull
    /* renamed from: c */
    public final e m7422c() {
        return End;
    }

    @NotNull
    /* renamed from: d */
    public final f m7423d() {
        return SpaceAround;
    }

    @NotNull
    /* renamed from: e */
    public final f m7424e() {
        return SpaceBetween;
    }

    @NotNull
    /* renamed from: f */
    public final f m7425f() {
        return SpaceEvenly;
    }

    @NotNull
    /* renamed from: g */
    public final e m7426g() {
        return Start;
    }

    @NotNull
    /* renamed from: h */
    public final m m7427h() {
        return Top;
    }

    /* renamed from: i */
    public final void m7428i(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i14 = 0;
        int i15 = 0;
        for (int i16 : size) {
            i15 += i16;
        }
        float f14 = (totalSize - i15) / 2;
        if (!reverseInput) {
            int length = size.length;
            int i17 = 0;
            while (i14 < length) {
                int i18 = size[i14];
                outPosition[i17] = Math.round(f14);
                f14 += i18;
                i14++;
                i17++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i19 = size[length2];
            outPosition[length2] = Math.round(f14);
            f14 += i19;
        }
    }

    /* renamed from: j */
    public final void m7429j(@NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i14 = 0;
        if (!reverseInput) {
            int length = size.length;
            int i15 = 0;
            int i16 = 0;
            while (i14 < length) {
                int i17 = size[i14];
                outPosition[i15] = i16;
                i16 += i17;
                i14++;
                i15++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i18 = size[length2];
            outPosition[length2] = i14;
            i14 += i18;
        }
    }

    /* renamed from: k */
    public final void m7430k(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i14 = 0;
        int i15 = 0;
        for (int i16 : size) {
            i15 += i16;
        }
        int i17 = totalSize - i15;
        if (!reverseInput) {
            int length = size.length;
            int i18 = 0;
            while (i14 < length) {
                int i19 = size[i14];
                outPosition[i18] = i17;
                i17 += i19;
                i14++;
                i18++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i24 = size[length2];
            outPosition[length2] = i17;
            i17 += i24;
        }
    }

    /* renamed from: l */
    public final void m7431l(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i14 = 0;
        int i15 = 0;
        for (int i16 : size) {
            i15 += i16;
        }
        float length = !(size.length == 0) ? (totalSize - i15) / size.length : 0.0f;
        float f14 = length / 2;
        if (reverseInput) {
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i17 = size[length2];
                outPosition[length2] = Math.round(f14);
                f14 += i17 + length;
            }
            return;
        }
        int length3 = size.length;
        int i18 = 0;
        while (i14 < length3) {
            int i19 = size[i14];
            outPosition[i18] = Math.round(f14);
            f14 += i19 + length;
            i14++;
            i18++;
        }
    }

    /* renamed from: m */
    public final void m7432m(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        if (size.length == 0) {
            return;
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 : size) {
            i15 += i16;
        }
        float fMax = (totalSize - i15) / Math.max(ArraysKt___ArraysKt.m123247b0(size), 1);
        float f14 = (reverseInput && size.length == 1) ? fMax : 0.0f;
        if (reverseInput) {
            for (int length = size.length - 1; -1 < length; length--) {
                int i17 = size[length];
                outPosition[length] = Math.round(f14);
                f14 += i17 + fMax;
            }
            return;
        }
        int length2 = size.length;
        int i18 = 0;
        while (i14 < length2) {
            int i19 = size[i14];
            outPosition[i18] = Math.round(f14);
            f14 += i19 + fMax;
            i14++;
            i18++;
        }
    }

    /* renamed from: n */
    public final void m7433n(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i14 = 0;
        int i15 = 0;
        for (int i16 : size) {
            i15 += i16;
        }
        float length = (totalSize - i15) / (size.length + 1);
        if (reverseInput) {
            float f14 = length;
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i17 = size[length2];
                outPosition[length2] = Math.round(f14);
                f14 += i17 + length;
            }
            return;
        }
        int length3 = size.length;
        float f15 = length;
        int i18 = 0;
        while (i14 < length3) {
            int i19 = size[i14];
            outPosition[i18] = Math.round(f15);
            f15 += i19 + length;
            i14++;
            i18++;
        }
    }

    @NotNull
    /* renamed from: o */
    public final f m7434o(float space) {
        return new j(space, true, n.f10137d, null);
    }

    @NotNull
    /* renamed from: p */
    public final e m7435p(float space, @NotNull InterfaceC3070c.b alignment) {
        return new j(space, true, new o(alignment), null);
    }

    @NotNull
    /* renamed from: q */
    public final m m7436q(float space, @NotNull InterfaceC3070c.c alignment) {
        return new j(space, false, new p(alignment), null);
    }
}
