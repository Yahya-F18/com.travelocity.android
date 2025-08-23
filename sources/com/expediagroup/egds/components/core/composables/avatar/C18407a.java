package com.expediagroup.egds.components.core.composables.avatar;

import android.content.Context;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.C8509h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42760i;
import p396l2.C42762k;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p469o9.C57178i;
import p509p9.EnumC59715h;
import p607t1.C71326e;
import p607t1.C71327f;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import ub3.AbstractC75423c;
import ub3.C75421a;
import ub3.EnumC75422b;

/* compiled from: EGDSAvatar.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u000e\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a*\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lub3/c;", "type", "Lub3/b;", "size", "Landroidx/compose/ui/Modifier;", "modifier", "", "bordered", "", "b", "(Lub3/c;Lub3/b;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/k;", "", TextNodeElement.JSON_PROPERTY_TEXT, "e", "(Landroidx/compose/foundation/layout/k;Ljava/lang/String;Lub3/b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lub3/c$b;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Ll2/k;", "containerSize", "Landroidx/compose/ui/graphics/f2;", "avatarShape", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lub3/c$b;JLandroidx/compose/ui/graphics/f2;Landroidx/compose/runtime/a;I)V", "j", "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", "containerSizeInDp", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.avatar.a */
/* loaded from: classes7.dex */
public final class C18407a {

    /* compiled from: EGDSAvatar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC75423c.b f56270d;

        /* renamed from: e */
        public final /* synthetic */ long f56271e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3172f2 f56272f;

        /* renamed from: g */
        public final /* synthetic */ int f56273g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC75423c.b bVar, long j14, InterfaceC3172f2 interfaceC3172f2, int i14) {
            super(2);
            this.f56270d = bVar;
            this.f56271e = j14;
            this.f56272f = interfaceC3172f2;
            this.f56273g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18407a.m45696a(this.f56270d, this.f56271e, this.f56272f, interfaceC3048a, C53512x1.m167679a(this.f56273g | 1));
        }
    }

    /* compiled from: EGDSAvatar.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.a$b */
    public static final class b extends Lambda implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f56274d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C42762k> f56275e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42762k> interfaceC53449i1) {
            super(1);
            this.f56274d = interfaceC42755d;
            this.f56275e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m45706a(long j14) {
            InterfaceC53449i1<C42762k> interfaceC53449i1 = this.f56275e;
            InterfaceC42755d interfaceC42755d = this.f56274d;
            C18407a.m45699d(interfaceC53449i1, C42760i.m134774b(interfaceC42755d.mo6764w(C42769r.m134846g(j14)), interfaceC42755d.mo6764w(C42769r.m134845f(j14))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m45706a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSAvatar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.a$c */
    public static final class c extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC75423c f56276d;

        /* renamed from: e */
        public final /* synthetic */ RoundedCornerShape f56277e;

        /* renamed from: f */
        public final /* synthetic */ EnumC75422b f56278f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<C42762k> f56279g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC75423c abstractC75423c, RoundedCornerShape roundedCornerShape, EnumC75422b enumC75422b, InterfaceC53449i1<C42762k> interfaceC53449i1) {
            super(3);
            this.f56276d = abstractC75423c;
            this.f56277e = roundedCornerShape;
            this.f56278f = enumC75422b;
            this.f56279g = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m45707a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(268183351, i15, -1, "com.expediagroup.egds.components.core.composables.avatar.EGDSAvatar.<anonymous> (EGDSAvatar.kt:86)");
            }
            AbstractC75423c abstractC75423c = this.f56276d;
            if (abstractC75423c instanceof AbstractC75423c.b) {
                interfaceC3048a.mo12271u(-118842535);
                C18407a.m45696a((AbstractC75423c.b) this.f56276d, C18407a.m45698c(this.f56279g), this.f56277e, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC75423c instanceof AbstractC75423c.a) {
                interfaceC3048a.mo12271u(-118712304);
                C2801r1.m11139a(C71326e.m223049c(((AbstractC75423c.a) this.f56276d).getIcon(), interfaceC3048a, 0), ((AbstractC75423c.a) this.f56276d).getContentDescription(), C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C71327f.m223050a(this.f56278f.getIconSize(), interfaceC3048a, 0)), "avatarIcon"), C75421a.f305393a.m236540c(interfaceC3048a, 6), interfaceC3048a, 8, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC75423c instanceof AbstractC75423c.c) {
                interfaceC3048a.mo12271u(-118274553);
                C18407a.m45700e(BoxWithConstraints, ((AbstractC75423c.c) this.f56276d).getText(), this.f56278f, null, interfaceC3048a, i15 & 14, 4);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-118138742);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m45707a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSAvatar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC75423c f56280d;

        /* renamed from: e */
        public final /* synthetic */ EnumC75422b f56281e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56282f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56283g;

        /* renamed from: h */
        public final /* synthetic */ int f56284h;

        /* renamed from: i */
        public final /* synthetic */ int f56285i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC75423c abstractC75423c, EnumC75422b enumC75422b, Modifier modifier, boolean z14, int i14, int i15) {
            super(2);
            this.f56280d = abstractC75423c;
            this.f56281e = enumC75422b;
            this.f56282f = modifier;
            this.f56283g = z14;
            this.f56284h = i14;
            this.f56285i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18407a.m45697b(this.f56280d, this.f56281e, this.f56282f, this.f56283g, interfaceC3048a, C53512x1.m167679a(this.f56284h | 1), this.f56285i);
        }
    }

    /* compiled from: EGDSAvatar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f56286d;

        /* renamed from: e */
        public final /* synthetic */ String f56287e;

        /* renamed from: f */
        public final /* synthetic */ EnumC75422b f56288f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f56289g;

        /* renamed from: h */
        public final /* synthetic */ int f56290h;

        /* renamed from: i */
        public final /* synthetic */ int f56291i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC2021k interfaceC2021k, String str, EnumC75422b enumC75422b, Modifier modifier, int i14, int i15) {
            super(2);
            this.f56286d = interfaceC2021k;
            this.f56287e = str;
            this.f56288f = enumC75422b;
            this.f56289g = modifier;
            this.f56290h = i14;
            this.f56291i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18407a.m45700e(this.f56286d, this.f56287e, this.f56288f, this.f56289g, interfaceC3048a, C53512x1.m167679a(this.f56290h | 1), this.f56291i);
        }
    }

    /* compiled from: EGDSAvatar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.a$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56292d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(1);
            this.f56292d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f56292d);
        }
    }

    /* compiled from: EGDSAvatar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.avatar.a$g */
    public static final class g extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f56293d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14) {
            super(3);
            this.f56293d = z14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m45708a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1156398282);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1156398282, i14, -1, "com.expediagroup.egds.components.core.composables.avatar.avatarBorder.<anonymous> (EGDSAvatar.kt:189)");
            }
            if (this.f56293d) {
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                composed = BorderKt.m6643e(composed, C1962k.m7183a(c18518c.m48367h(interfaceC3048a, i15), C75421a.f305393a.m236539b(interfaceC3048a, 6)), C2329e.m8720d(c18518c.m48375i(interfaceC3048a, i15)));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m45708a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final void m45696a(AbstractC75423c.b bVar, long j14, InterfaceC3172f2 interfaceC3172f2, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC75423c.b bVar2;
        int i15;
        Pair pair;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-186452862);
        if ((i14 & 14) == 0) {
            bVar2 = bVar;
            i15 = (interfaceC3048aMo12172C.mo12268t(bVar2) ? 4 : 2) | i14;
        } else {
            bVar2 = bVar;
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC3172f2) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-186452862, i15, -1, "com.expediagroup.egds.components.core.composables.avatar.AvatarImage (EGDSAvatar.kt:142)");
            }
            Modifier modifierM7590y = C2043r1.m7590y(C3080h.m12843a(Modifier.INSTANCE, interfaceC3172f2), C42762k.m134793j(j14), C42762k.m134792i(j14), C42762k.m134793j(j14), C42762k.m134792i(j14));
            AbstractC62206h imageType = bVar2.getImageType();
            if (imageType instanceof AbstractC62206h.Local) {
                interfaceC3048aMo12172C.mo12271u(140570675);
                pair = new Pair(C3519q2.m15206a(modifierM7590y, "localAvatarImage"), C71326e.m223049c(((AbstractC62206h.Local) imageType).getResId(), interfaceC3048aMo12172C, 0));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(imageType instanceof AbstractC62206h.Remote)) {
                    interfaceC3048aMo12172C.mo12271u(1251277139);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(140808569);
                Modifier modifierM15206a = C3519q2.m15206a(modifierM7590y, "remoteAvatarImage");
                AbstractC62206h.Remote remote = (AbstractC62206h.Remote) imageType;
                C57178i.a aVarM178273v = new C57178i.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(remote.getUrl()).m178260i(C18376R.drawable.avatar__missing__fill).m178273v(EnumC59715h.FILL);
                if (remote.getDisplayPlaceholder()) {
                    aVarM178273v.m178264m(C18376R.drawable.avatar__missing__fill);
                }
                pair = new Pair(modifierM15206a, C8509h.m34586a(aVarM178273v.m178252a(), null, null, null, 0, interfaceC3048aMo12172C, 8, 30));
                interfaceC3048aMo12172C.mo12262r();
            }
            ImageKt.m6659a((AbstractC31158c) pair.m122968b(), bVar2.getContentDescription(), (Modifier) pair.m122967a(), null, InterfaceC3323l.INSTANCE.m14104b(), 0.0f, null, interfaceC3048aMo12172C, 24584, 104);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(bVar2, j14, interfaceC3172f2, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45697b(@org.jetbrains.annotations.NotNull ub3.AbstractC75423c r22, @org.jetbrains.annotations.NotNull ub3.EnumC75422b r23, androidx.compose.p019ui.Modifier r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.avatar.C18407a.m45697b(ub3.c, ub3.b, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final long m45698c(InterfaceC53449i1<C42762k> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: d */
    public static final void m45699d(InterfaceC53449i1<C42762k> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C42762k.m134786c(j14));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45700e(androidx.compose.foundation.layout.InterfaceC2021k r31, java.lang.String r32, ub3.EnumC75422b r33, androidx.compose.p019ui.Modifier r34, androidx.compose.runtime.InterfaceC3048a r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.avatar.C18407a.m45700e(androidx.compose.foundation.layout.k, java.lang.String, ub3.b, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Modifier m45705j(Modifier modifier, boolean z14) {
        return C3093f.m12880c(modifier, null, new g(z14), 1, null);
    }
}
