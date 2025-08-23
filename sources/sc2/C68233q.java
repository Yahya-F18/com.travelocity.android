package sc2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sy.C70663lj;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: PhotoGalleryReserveButton.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsy/lj;", "button", "", "isFullScreenGallery", "Lkotlin/Function1;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lsy/lj;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sc2.q */
/* loaded from: classes19.dex */
public final class C68233q {
    /* renamed from: c */
    public static final void m214125c(@NotNull final Modifier modifier, C70663lj c70663lj, boolean z14, Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2041567128);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c70663lj) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                c70663lj = null;
            }
            if (i18 != 0) {
                z14 = false;
            }
            if (i19 != 0) {
                interfaceC3048aMo12172C.mo12271u(1502909346);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sc2.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68233q.m214126d(((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2041567128, i16, -1, "com.eg.shareduicomponents.lodging.gallery.PhotoGalleryReserveButton (PhotoGalleryReserveButton.kt:19)");
            }
            if (z14) {
                new AbstractC82441k.Secondary(EnumC82438h.f340253g);
            } else {
                AbstractC82441k.b bVar = AbstractC82441k.b.f340271b;
            }
            if (z14) {
                C3519q2.m15206a(modifier, "PhotoFullScreenGalleryChooseARoomButton");
            } else {
                C3519q2.m15206a(modifier, "PhotoGalleryChooseARoomFloatingButton");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final C70663lj c70663lj2 = c70663lj;
        final boolean z15 = z14;
        final Function1<? super Boolean, Unit> function12 = function1;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2(c70663lj2, z15, function12, i14, i15) { // from class: sc2.p

                /* renamed from: e */
                public final /* synthetic */ boolean f273043e;

                /* renamed from: f */
                public final /* synthetic */ Function1 f273044f;

                /* renamed from: g */
                public final /* synthetic */ int f273045g;

                /* renamed from: h */
                public final /* synthetic */ int f273046h;

                {
                    this.f273043e = z15;
                    this.f273044f = function12;
                    this.f273045g = i14;
                    this.f273046h = i15;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68233q.m214127e(this.f273042d, null, this.f273043e, this.f273044f, this.f273045g, this.f273046h, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m214126d(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m214127e(Modifier modifier, C70663lj c70663lj, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214125c(modifier, c70663lj, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
