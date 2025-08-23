package com.expediagroup.egds.components.core.composables.avatar;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.InterfaceC42755d;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;

/* compiled from: EGDSAvatarGroup.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\f\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0003\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"", "Lub3/c;", "avatars", "Lub3/b;", "size", "Landroidx/compose/ui/Modifier;", "modifier", "", "visibleAvatarCount", "", "contentDescription", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lub3/b;Landroidx/compose/ui/Modifier;ILjava/lang/String;Landroidx/compose/runtime/a;II)V", "", "d", "(Lub3/b;Landroidx/compose/runtime/a;I)F", "", "areAllItemsVisible", "overlapFactor", "Lkotlin/Function0;", "content", "b", "(Landroidx/compose/ui/Modifier;ZFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/layout/k0;", "e", "(FZ)Landroidx/compose/ui/layout/k0;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSAvatarGroupKt {

    /* compiled from: EGDSAvatarGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$a */
    public static final class C18401a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56245d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18401a(String str) {
            super(1);
            this.f56245d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f56245d);
        }
    }

    /* compiled from: EGDSAvatarGroup.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$b */
    public static final class C18402b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC75423c> f56246d;

        /* renamed from: e */
        public final /* synthetic */ int f56247e;

        /* renamed from: f */
        public final /* synthetic */ EnumC75422b f56248f;

        /* compiled from: EGDSAvatarGroup.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$b$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f56249d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241640h0(semantics, true);
            }
        }

        /* compiled from: EGDSAvatarGroup.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$b$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final b f56250d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241640h0(semantics, true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18402b(List<? extends AbstractC75423c> list, int i14, EnumC75422b enumC75422b) {
            super(2);
            this.f56246d = list;
            this.f56247e = i14;
            this.f56248f = enumC75422b;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1439719903, i14, -1, "com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroup.<anonymous> (EGDSAvatarGroup.kt:47)");
            }
            List<AbstractC75423c> list = this.f56246d;
            int i15 = this.f56247e;
            EnumC75422b enumC75422b = this.f56248f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                AbstractC75423c abstractC75423c = (AbstractC75423c) obj;
                if (i16 < i15) {
                    interfaceC3048a.mo12271u(-142080752);
                    interfaceC3048a2 = interfaceC3048a;
                    C18407a.m45697b(abstractC75423c, enumC75422b, C3519q2.m15206a(C77028m.m241498f(Modifier.INSTANCE, false, a.f56249d, 1, null), "avatarGroupedItem"), true, interfaceC3048a2, 3072, 0);
                    interfaceC3048a.mo12262r();
                } else if (i16 == i15) {
                    interfaceC3048a.mo12271u(-141628679);
                    interfaceC3048a2 = interfaceC3048a;
                    C18407a.m45697b(new AbstractC75423c.c(FlightsConstants.PLUS_OPERATOR + (list.size() - i15)), enumC75422b, C3519q2.m15206a(C77028m.m241498f(Modifier.INSTANCE, false, b.f56250d, 1, null), "avatarOverflowItem"), true, interfaceC3048a2, 3072, 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    interfaceC3048a2.mo12271u(-141069005);
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a = interfaceC3048a2;
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSAvatarGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$c */
    public static final class C18403c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC75423c> f56251d;

        /* renamed from: e */
        public final /* synthetic */ EnumC75422b f56252e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56253f;

        /* renamed from: g */
        public final /* synthetic */ int f56254g;

        /* renamed from: h */
        public final /* synthetic */ String f56255h;

        /* renamed from: i */
        public final /* synthetic */ int f56256i;

        /* renamed from: j */
        public final /* synthetic */ int f56257j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18403c(List<? extends AbstractC75423c> list, EnumC75422b enumC75422b, Modifier modifier, int i14, String str, int i15, int i16) {
            super(2);
            this.f56251d = list;
            this.f56252e = enumC75422b;
            this.f56253f = modifier;
            this.f56254g = i14;
            this.f56255h = str;
            this.f56256i = i15;
            this.f56257j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSAvatarGroupKt.m45689a(this.f56251d, this.f56252e, this.f56253f, this.f56254g, this.f56255h, interfaceC3048a, C53512x1.m167679a(this.f56256i | 1), this.f56257j);
        }
    }

    /* compiled from: EGDSAvatarGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$d */
    public static final class C18404d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56258d;

        /* renamed from: e */
        public final /* synthetic */ boolean f56259e;

        /* renamed from: f */
        public final /* synthetic */ float f56260f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f56261g;

        /* renamed from: h */
        public final /* synthetic */ int f56262h;

        /* renamed from: i */
        public final /* synthetic */ int f56263i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18404d(Modifier modifier, boolean z14, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f56258d = modifier;
            this.f56259e = z14;
            this.f56260f = f14;
            this.f56261g = function2;
            this.f56262h = i14;
            this.f56263i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSAvatarGroupKt.m45690b(this.f56258d, this.f56259e, this.f56260f, this.f56261g, interfaceC3048a, C53512x1.m167679a(this.f56262h | 1), this.f56263i);
        }
    }

    /* renamed from: a */
    public static final void m45689a(@NotNull List<? extends AbstractC75423c> avatars, @NotNull EnumC75422b size, Modifier modifier, int i14, String str, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        int i17;
        int size2;
        int i18;
        int i19;
        boolean z14;
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        Intrinsics.checkNotNullParameter(size, "size");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-143628843);
        Modifier modifier2 = (i16 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if ((i16 & 8) != 0) {
            i17 = i15;
            i18 = i17 & (-7169);
            size2 = avatars.size();
        } else {
            i17 = i15;
            size2 = i14;
            i18 = i17;
        }
        Modifier modifierM241498f = null;
        String str2 = (i16 & 16) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-143628843, i18, -1, "com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroup (EGDSAvatarGroup.kt:29)");
        }
        if (size2 > avatars.size()) {
            throw new IllegalArgumentException("visibleAvatarCount can not be greater than the number of avatars");
        }
        if (size == EnumC75422b.f305397m) {
            throw new IllegalArgumentException("Avatar group cannot be Extra Large");
        }
        if (!avatars.isEmpty()) {
            if (size2 == avatars.size()) {
                i19 = i18;
                z14 = true;
            } else {
                i19 = i18;
                z14 = false;
            }
            float fM45692d = m45692d(size, interfaceC3048aMo12172C, (i19 >> 3) & 14);
            interfaceC3048aMo12172C.mo12271u(664382405);
            interfaceC3048aMo12172C.mo12271u(664383805);
            if (str2 != null) {
                interfaceC3048aMo12172C.mo12271u(133955396);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str2);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C18401a(str2);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM241498f = C77028m.m241498f(modifier2, false, (Function1) objMo12199O, 1, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (modifierM241498f == null) {
                modifierM241498f = modifier2;
            }
            interfaceC3048aMo12172C.mo12262r();
            m45690b(C3519q2.m15206a(modifierM241498f, "EGDSAvatarGroup"), z14, fM45692d, C76975c.m241308e(-1439719903, true, new C18402b(avatars, size2, size), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C18403c(avatars, size, modifier2, size2, str2, i17, i16));
        }
    }

    /* renamed from: b */
    public static final void m45690b(Modifier modifier, boolean z14, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1419873198);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        int i19 = i15 & 4;
        if (i19 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = false;
            }
            if (i19 != 0) {
                f14 = 0.5f;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1419873198, i16, -1, "com.expediagroup.egds.components.core.composables.avatar.OverlappingRow (EGDSAvatarGroup.kt:97)");
            }
            InterfaceC3321k0 interfaceC3321k0M45693e = m45693e(f14, z14);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            int i24 = (((((i16 << 3) & 112) | ((i16 >> 9) & 14)) << 6) & 896) | 6;
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M45693e, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i24 >> 6) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        boolean z15 = z14;
        float f15 = f14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C18404d(modifier2, z15, f15, function2, i14, i15));
        }
    }

    /* renamed from: d */
    public static final float m45692d(EnumC75422b enumC75422b, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-155963979);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-155963979, i14, -1, "com.expediagroup.egds.components.core.composables.avatar.overlapFactor (EGDSAvatarGroup.kt:83)");
        }
        Integer groupedWidth = enumC75422b.getGroupedWidth();
        Intrinsics.m123812g(groupedWidth);
        float fM223050a = C71327f.m223050a(groupedWidth.intValue(), interfaceC3048a, 0);
        float fM223050a2 = C71327f.m223050a(enumC75422b.getAvatarSize(), interfaceC3048a, 0);
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        float fMo6765w1 = interfaceC42755d.mo6765w1(fM223050a) / interfaceC42755d.mo6765w1(fM223050a2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6765w1;
    }

    /* renamed from: e */
    public static final InterfaceC3321k0 m45693e(final float f14, final boolean z14) {
        return new InterfaceC3321k0() { // from class: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$overlappingRowMeasurePolicy$1

            /* compiled from: EGDSAvatarGroup.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$overlappingRowMeasurePolicy$1$a */
            public static final class C18405a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List<AbstractC3298c1> f56266d;

                /* renamed from: e */
                public final /* synthetic */ float f56267e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C18405a(List<? extends AbstractC3298c1> list, float f14) {
                    super(1);
                    this.f56266d = list;
                    this.f56267e = f14;
                }

                /* renamed from: a */
                public final void m45694a(@NotNull AbstractC3298c1.a layout) {
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    Iterator<AbstractC3298c1> it = this.f56266d.iterator();
                    int i14 = 0;
                    while (it.hasNext()) {
                        layout.m14020l(it.next(), i14, 0, 0.0f);
                        i14 += (int) (r3.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * this.f56267e);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m45694a(aVar);
                    return Unit.f159932a;
                }
            }

            /* compiled from: EGDSAvatarGroup.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt$overlappingRowMeasurePolicy$1$b */
            public static final class C18406b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ ArrayList<AbstractC3298c1> f56268d;

                /* renamed from: e */
                public final /* synthetic */ float f56269e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C18406b(ArrayList<AbstractC3298c1> arrayList, float f14) {
                    super(1);
                    this.f56268d = arrayList;
                    this.f56269e = f14;
                }

                /* renamed from: a */
                public final void m45695a(@NotNull AbstractC3298c1.a layout) {
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    ArrayList<AbstractC3298c1> arrayList = this.f56268d;
                    float f14 = this.f56269e;
                    int i14 = 0;
                    int i15 = 0;
                    for (Object obj : arrayList) {
                        int i16 = i14 + 1;
                        if (i14 < 0) {
                            C41063f.m123537x();
                        }
                        AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
                        AbstractC3298c1.a aVar = layout;
                        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, i15, 0, 0.0f, 4, null);
                        i15 += i14 < arrayList.size() + (-1) ? (int) (abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * f14) : 0;
                        layout = aVar;
                        i14 = i16;
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m45695a(aVar);
                    return Unit.f159932a;
                }
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            @NotNull
            /* renamed from: c */
            public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 MeasurePolicy, @NotNull List<? extends InterfaceC3318j0> measurables, long j14) {
                int i14;
                Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                if (z14) {
                    List<? extends InterfaceC3318j0> list = measurables;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(j14));
                    }
                    Iterator it4 = arrayList.iterator();
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i15 = ((AbstractC3298c1) it4.next()).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                    loop1: while (true) {
                        i14 = i15;
                        while (it4.hasNext()) {
                            i15 = ((AbstractC3298c1) it4.next()).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                            if (i14 < i15) {
                                break;
                            }
                        }
                    }
                    Iterator it5 = arrayList.subList(1, arrayList.size()).iterator();
                    int i16 = 0;
                    while (it5.hasNext()) {
                        i16 += ((AbstractC3298c1) it5.next()).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    }
                    return InterfaceC3327m0.m14130T0(MeasurePolicy, (int) ((i16 * f14) + ((AbstractC3298c1) arrayList.get(0)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), i14, null, new C18405a(arrayList, f14), 4, null);
                }
                ArrayList arrayList2 = new ArrayList();
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = ((InterfaceC3318j0) CollectionsKt.m123304G0(measurables)).mo14089Y0(j14);
                int i17 = 0;
                int i18 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int i19 = 0;
                for (Object obj : measurables) {
                    int i24 = i19 + 1;
                    if (i19 < 0) {
                        C41063f.m123537x();
                    }
                    InterfaceC3318j0 interfaceC3318j0 = (InterfaceC3318j0) obj;
                    if (i19 != measurables.size() - 1) {
                        arrayList2.add(interfaceC3318j0.mo14089Y0(C42754c.m134739a(i18, i18, i18, i18)));
                    }
                    i19 = i24;
                }
                arrayList2.add(abstractC3298c1Mo14089Y0);
                List listSubList = arrayList2.subList(0, arrayList2.size() - 1);
                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                float f15 = f14;
                while (listSubList.iterator().hasNext()) {
                    i17 += (int) (((AbstractC3298c1) r12.next()).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * f15);
                }
                return InterfaceC3327m0.m14130T0(MeasurePolicy, i17 + ((AbstractC3298c1) CollectionsKt.m123304G0(arrayList2)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i18, null, new C18406b(arrayList2, f14), 4, null);
            }
        };
    }
}
