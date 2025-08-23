package kotlin;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.C3177h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p222ey.UniversalProfileHeadingFragment;
import p396l2.C42759h;
import xv3.InterfaceC84103o0;

/* compiled from: ProfileUploadConfirmation.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\u0010\u0010\b\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroid/net/Uri;", "profileUri", "Lpw1/d1;", "avatarUploadData", "", "b", "(Landroid/net/Uri;Lpw1/d1;Landroidx/compose/runtime/a;I)V", "Landroid/graphics/Bitmap;", "bitmap", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.x2 */
/* loaded from: classes18.dex */
public final class C61330x2 {

    /* compiled from: ProfileUploadConfirmation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profileUpdate.ProfileUploadConfirmationKt$ProfileUploadSuccessComponent$1$1", m123675f = "ProfileUploadConfirmation.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pw1.x2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f243888d;

        /* renamed from: e */
        public int f243889e;

        /* renamed from: f */
        public final /* synthetic */ Uri f243890f;

        /* renamed from: g */
        public final /* synthetic */ Context f243891g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Bitmap> f243892h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Uri uri, Context context, InterfaceC53449i1<Bitmap> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f243890f = uri;
            this.f243891g = context;
            this.f243892h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f243890f, this.f243891g, this.f243892h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC53449i1<Bitmap> interfaceC53449i1;
            Bitmap bitmap;
            InterfaceC53449i1<Bitmap> interfaceC53449i12;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f243889e;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                interfaceC53449i1 = this.f243892h;
                Uri uri = this.f243890f;
                bitmap = null;
                if (uri != null) {
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (string.length() <= 0) {
                        uri = null;
                    }
                    if (uri != null) {
                        Context context = this.f243891g;
                        this.f243888d = interfaceC53449i1;
                        this.f243889e = 1;
                        Object objM191509b = C61324w1.m191509b(context, uri, this);
                        if (objM191509b == objM68194g) {
                            return objM68194g;
                        }
                        obj = objM191509b;
                        interfaceC53449i12 = interfaceC53449i1;
                    }
                }
                C61330x2.m191517d(interfaceC53449i1, bitmap);
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC53449i12 = (InterfaceC53449i1) this.f243888d;
            ResultKt.m122984b(obj);
            bitmap = (Bitmap) obj;
            interfaceC53449i1 = interfaceC53449i12;
            C61330x2.m191517d(interfaceC53449i1, bitmap);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: b */
    public static final void m191515b(final Uri uri, @NotNull final AvatarUploadData avatarUploadData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        Modifier.Companion companion;
        C18518c c18518c;
        ?? r04;
        InterfaceC53449i1 interfaceC53449i1;
        int i16;
        Intrinsics.checkNotNullParameter(avatarUploadData, "avatarUploadData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(98785488);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uri) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(avatarUploadData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(98785488, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ProfileUploadSuccessComponent (ProfileUploadConfirmation.kt:36)");
            }
            UniversalProfileHeadingFragment heading = avatarUploadData.getHeading();
            String title = heading.getTitle();
            String description = heading.getDescription();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-1485368337);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1485366015);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(uri) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new a(uri, context, interfaceC53449i12, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion3, 0.0f, 1, null);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion4.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c2.m48477u5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(441961925);
            if (title != null) {
                interfaceC53449i1 = interfaceC53449i12;
                i16 = i17;
                str = description;
                companion = companion3;
                c18518c = c18518c2;
                r04 = 0;
                C18465v0.m46468a(title, new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7350m(c2044s.mo7548c(companion3, companion4.m12808k()), c18518c2.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 2, null), "avatarUploadSuccessTitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            } else {
                str = description;
                companion = companion3;
                c18518c = c18518c2;
                r04 = 0;
                interfaceC53449i1 = interfaceC53449i12;
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, r04);
            interfaceC3048aMo12172C.mo12271u(441976601);
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.d(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7350m(c2044s.mo7548c(companion, companion4.m12808k()), c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), "avatarUploadSuccessDescription"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            Bitmap bitmapM191516c = m191516c(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(441989376);
            if (bitmapM191516c != null) {
                ImageKt.m6660b(C3177h.m13343c(bitmapM191516c), "Captured image", C3519q2.m15206a(C3080h.m12843a(C1998d1.m7348k(C2012h.m7455b(C2043r1.m7587v(C1998d1.m7352o(companion, c18518c.m48477u5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), C42759h.m134762p(Math.min(bitmapM191516c.getWidth(), bitmapM191516c.getHeight()))), 1.0f, r04, 2, null), c18518c.m48128C5(interfaceC3048aMo12172C, i16)), C2329e.m8723g()), "avatarUploadSuccessImage"), null, InterfaceC3323l.INSTANCE.m14103a(), 0.0f, null, 0, interfaceC3048aMo12172C, 24624, 232);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.w2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61330x2.m191518e(uri, avatarUploadData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Bitmap m191516c(InterfaceC53449i1<Bitmap> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: d */
    public static final void m191517d(InterfaceC53449i1<Bitmap> interfaceC53449i1, Bitmap bitmap) {
        interfaceC53449i1.setValue(bitmap);
    }

    /* renamed from: e */
    public static final Unit m191518e(Uri uri, AvatarUploadData avatarUploadData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191515b(uri, avatarUploadData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
