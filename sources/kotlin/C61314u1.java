package kotlin;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import ge.EgdsButton;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p163d.C21019c;
import p163d.C21024h;
import p222ey.UniversalProfileChoosePhotoSheetFragment;
import p255g.C28648c;
import p255g.C28657l;
import p255g.C28660o;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import za3.C87004d;

/* compiled from: ChooseFromGalleryAndCameraBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000e\u001ad\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001aX\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00182\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0\u00182\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u001b\u001aK\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c0\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0\u00182\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001f\u0010 \u001ae\u0010$\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c0\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0\u00182\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0018H\u0007¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0019H\u0001¢\u0006\u0004\b'\u0010(\u001a}\u0010.\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u00192\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c0\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0\u00182\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0018H\u0007¢\u0006\u0004\b.\u0010/\u001a-\u00103\u001a\u00020\u00042\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u00192\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0001¢\u0006\u0004\b3\u00104¨\u00067²\u0006\u0010\u00105\u001a\u0004\u0018\u00010\u00068\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00106\u001a\u0004\u0018\u00010\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ley/w1;", "choosePhotoSheet", "Lkotlin/Function1;", "Lpw1/x1;", "", "onPermissionDenied", "Landroid/net/Uri;", "Lkotlin/ParameterName;", "name", "uri", "onUriReceived", "Lcq1/j;", "bottomSheetDialogHelper", "Lkotlin/Function0;", "onClosed", "u", "(Ley/w1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcq1/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "Ljava/io/File;", "R", "(Landroid/content/Context;)Ljava/io/File;", "w", "(Ley/w1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcq1/j;Landroidx/compose/runtime/a;II)V", "onResult", "Ld/h;", "", "I", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ld/h;", "", "E", "cameraLauncher", "G", "(Ld/h;Lkotlin/jvm/functions/Function1;Landroid/net/Uri;Landroidx/compose/runtime/a;I)Ld/h;", "context", "permissionLauncher", "galleryLauncher", "s", "(Landroid/content/Context;Landroid/net/Uri;Ley/w1;Ld/h;Ld/h;Ld/h;Landroidx/compose/runtime/a;I)V", "title", "O", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "cameraIcon", "cameraLabel", "galleryIcon", "galleryLabel", "K", "(Landroid/content/Context;Landroid/net/Uri;ILjava/lang/String;ILjava/lang/String;Ld/h;Ld/h;Ld/h;Landroidx/compose/runtime/a;I)V", "iconRes", PillElement.JSON_PROPERTY_LABEL, "onClick", "p", "(ILjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "imageUri", "capturedImageUri", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.u1 */
/* loaded from: classes18.dex */
public final class C61314u1 {

    /* compiled from: ChooseFromGalleryAndCameraBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw1.u1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileChoosePhotoSheetFragment f243840d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC61329x1, Unit> f243841e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Uri, Unit> f243842f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f243843g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment, Function1<? super EnumC61329x1, Unit> function1, Function1<? super Uri, Unit> function12, C20475j c20475j) {
            this.f243840d = universalProfileChoosePhotoSheetFragment;
            this.f243841e = function1;
            this.f243842f = function12;
            this.f243843g = c20475j;
        }

        /* renamed from: a */
        public final void m191475a(InterfaceC3048a interfaceC3048a, int i14) throws IOException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-154401153, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ChooseFromGalleryAndCameraBottomSheet.<anonymous> (ChooseFromGalleryAndCameraBottomSheet.kt:73)");
            }
            C61314u1.m191471w(this.f243840d, this.f243841e, this.f243842f, this.f243843g, interfaceC3048a, C20475j.f70343e << 9, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws IOException {
            m191475a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m191431A(InterfaceC53449i1<Uri> interfaceC53449i1, Uri uri) {
        interfaceC53449i1.setValue(uri);
    }

    /* renamed from: B */
    public static final Uri m191432B(InterfaceC53449i1<Uri> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: C */
    public static final void m191433C(InterfaceC53449i1<Uri> interfaceC53449i1, Uri uri) {
        interfaceC53449i1.setValue(uri);
    }

    /* renamed from: D */
    public static final Unit m191434D(InterfaceC53449i1 interfaceC53449i1, Uri uri) {
        m191431A(interfaceC53449i1, uri);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: E */
    public static final C21024h<Uri, Boolean> m191435E(@NotNull final Function1<? super Boolean, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-1167606826);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1167606826, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.SetupCameraLauncher (ChooseFromGalleryAndCameraBottomSheet.kt:155)");
        }
        C28660o c28660o = new C28660o();
        interfaceC3048a.mo12271u(524327576);
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(onResult)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: pw1.l1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61314u1.m191436F(onResult, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C21024h<Uri, Boolean> c21024hM61603a = C21019c.m61603a(c28660o, (Function1) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM61603a;
    }

    /* renamed from: F */
    public static final Unit m191436F(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: G */
    public static final C21024h<String, Boolean> m191437G(@NotNull final C21024h<Uri, Boolean> cameraLauncher, @NotNull final Function1<? super EnumC61329x1, Unit> onPermissionDenied, @NotNull final Uri uri, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(cameraLauncher, "cameraLauncher");
        Intrinsics.checkNotNullParameter(onPermissionDenied, "onPermissionDenied");
        Intrinsics.checkNotNullParameter(uri, "uri");
        interfaceC3048a.mo12271u(-1714979420);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1714979420, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.SetupCameraPermissionLauncher (ChooseFromGalleryAndCameraBottomSheet.kt:166)");
        }
        C28657l c28657l = new C28657l();
        interfaceC3048a.mo12271u(-765583861);
        boolean z14 = true;
        boolean zMo12203Q = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12203Q(cameraLauncher)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(uri);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(onPermissionDenied)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean z15 = zMo12203Q | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: pw1.n1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61314u1.m191438H(cameraLauncher, uri, onPermissionDenied, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C21024h<String, Boolean> c21024hM61603a = C21019c.m61603a(c28657l, (Function1) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM61603a;
    }

    /* renamed from: H */
    public static final Unit m191438H(C21024h c21024h, Uri uri, Function1 function1, boolean z14) {
        if (z14) {
            c21024h.m77483a(uri);
        } else {
            function1.invoke(EnumC61329x1.f243884d);
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: I */
    public static final C21024h<String, Uri> m191439I(@NotNull final Function1<? super Uri, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(1748850245);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1748850245, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.SetupGalleryLauncher (ChooseFromGalleryAndCameraBottomSheet.kt:146)");
        }
        C28648c c28648c = new C28648c();
        interfaceC3048a.mo12271u(-436637902);
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(onResult)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: pw1.f1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61314u1.m191440J(onResult, (Uri) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C21024h<String, Uri> c21024hM61603a = C21019c.m61603a(c28648c, (Function1) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM61603a;
    }

    /* renamed from: J */
    public static final Unit m191440J(Function1 function1, Uri uri) {
        function1.invoke(uri);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m191441K(@NotNull final Context context, @NotNull final Uri uri, final int i14, @NotNull final String cameraLabel, final int i15, @NotNull final String galleryLabel, @NotNull final C21024h<String, Boolean> permissionLauncher, @NotNull final C21024h<Uri, Boolean> cameraLauncher, @NotNull final C21024h<String, Uri> galleryLauncher, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cameraLabel, "cameraLabel");
        Intrinsics.checkNotNullParameter(galleryLabel, "galleryLabel");
        Intrinsics.checkNotNullParameter(permissionLauncher, "permissionLauncher");
        Intrinsics.checkNotNullParameter(cameraLauncher, "cameraLauncher");
        Intrinsics.checkNotNullParameter(galleryLauncher, "galleryLauncher");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2089172593);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(context) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(uri) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(cameraLabel) ? 2048 : 1024;
        }
        if ((i16 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(galleryLabel) ? 131072 : 65536;
        }
        if ((1572864 & i16) == 0) {
            i17 |= (i16 & 2097152) == 0 ? interfaceC3048aMo12172C.mo12268t(permissionLauncher) : interfaceC3048aMo12172C.mo12203Q(permissionLauncher) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i16) == 0) {
            i17 |= (i16 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) == 0 ? interfaceC3048aMo12172C.mo12268t(cameraLauncher) : interfaceC3048aMo12172C.mo12203Q(cameraLauncher) ? 8388608 : 4194304;
        }
        if ((100663296 & i16) == 0) {
            i17 |= (i16 & 134217728) == 0 ? interfaceC3048aMo12172C.mo12268t(galleryLauncher) : interfaceC3048aMo12172C.mo12203Q(galleryLauncher) ? 67108864 : 33554432;
        }
        if ((38347923 & i17) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2089172593, i17, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.SheetAction (ChooseFromGalleryAndCameraBottomSheet.kt:247)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(C3519q2.m15206a(companion, "CameraGalleryRow"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            int i18 = i17;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-109256671);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | ((i18 & 29360128) == 8388608 || ((i18 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 && interfaceC3048aMo12172C.mo12203Q(cameraLauncher))) | interfaceC3048aMo12172C.mo12203Q(uri) | ((i18 & 3670016) == 1048576 || ((i18 & 2097152) != 0 && interfaceC3048aMo12172C.mo12203Q(permissionLauncher)));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pw1.o1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61314u1.m191442L(context, cameraLauncher, uri, permissionLauncher);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m191464p(i14, cameraLabel, (Function0) objMo12199O, interfaceC3048aMo12172C, (i18 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.6f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-109239082);
            boolean z14 = (i18 & 234881024) == 67108864 || ((i18 & 134217728) != 0 && interfaceC3048aMo12172C.mo12203Q(galleryLauncher));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: pw1.p1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61314u1.m191443M(galleryLauncher);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m191464p(i15, galleryLabel, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i18 >> 12) & WebSocketProtocol.PAYLOAD_SHORT);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61314u1.m191444N(context, uri, i14, cameraLabel, i15, galleryLabel, permissionLauncher, cameraLauncher, galleryLauncher, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m191442L(Context context, C21024h c21024h, Uri uri, C21024h c21024h2) {
        if (C0149a.checkSelfPermission(context, "android.permission.CAMERA") == 0) {
            c21024h.m77483a(uri);
        } else {
            c21024h2.m77483a("android.permission.CAMERA");
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m191443M(C21024h c21024h) {
        c21024h.m77483a("image/*");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m191444N(Context context, Uri uri, int i14, String str, int i15, String str2, C21024h c21024h, C21024h c21024h2, C21024h c21024h3, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m191441K(context, uri, i14, str, i15, str2, c21024h, c21024h2, c21024h3, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m191445O(@NotNull final String title, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2107012362);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2107012362, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.SheetTitle (ChooseFromGalleryAndCameraBottomSheet.kt:227)");
            }
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(914451731);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw1.r1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61314u1.m191446P((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(title, dVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), ""), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.d.f208128f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61314u1.m191447Q(title, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m191446P(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "");
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m191447Q(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191445O(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: R */
    public static final File m191448R(@NotNull Context context) throws IOException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        File fileCreateTempFile = File.createTempFile("JPEG_" + new SimpleDateFormat("yyyy_MM_dd_HH:mm:ss", Locale.US).format(new Date()) + "_", ".jpg", context.getExternalCacheDir());
        Intrinsics.m123812g(fileCreateTempFile);
        return fileCreateTempFile;
    }

    /* renamed from: p */
    public static final void m191464p(int i14, @NotNull String label, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        final String str;
        final int i17;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(598078484);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(label) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
            str = label;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(598078484, i18, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ActionColumn (ChooseFromGalleryAndCameraBottomSheet.kt:284)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7563G = C2043r1.m7563G(companion, null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7563G, 0.0f, c18518c.m48136D5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-1617915905);
            boolean z14 = (i18 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pw1.t1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61314u1.m191465q(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18470y.m46503d(i14, EnumC59867a.f237979j, companion, null, C18516a.f60310a.m47198Rl(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, (i18 & 14) | 432, 8);
            str = label;
            i17 = i14;
            C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, ((i18 >> 3) & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61314u1.m191466r(i17, str, onClick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m191465q(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m191466r(int i14, String str, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191464p(i14, str, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m191467s(@NotNull final Context context, @NotNull final Uri uri, @NotNull final UniversalProfileChoosePhotoSheetFragment choosePhotoSheet, @NotNull final C21024h<String, Boolean> permissionLauncher, @NotNull final C21024h<Uri, Boolean> cameraLauncher, @NotNull final C21024h<String, Uri> galleryLauncher, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(choosePhotoSheet, "choosePhotoSheet");
        Intrinsics.checkNotNullParameter(permissionLauncher, "permissionLauncher");
        Intrinsics.checkNotNullParameter(cameraLauncher, "cameraLauncher");
        Intrinsics.checkNotNullParameter(galleryLauncher, "galleryLauncher");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1152364455);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(context) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uri) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(choosePhotoSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(permissionLauncher) : interfaceC3048aMo12172C.mo12203Q(permissionLauncher) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(cameraLauncher) : interfaceC3048aMo12172C.mo12203Q(cameraLauncher) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= (262144 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(galleryLauncher) : interfaceC3048aMo12172C.mo12203Q(galleryLauncher) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1152364455, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ChooseActionColumn (ChooseFromGalleryAndCameraBottomSheet.kt:185)");
            }
            String title = choosePhotoSheet.getTitle();
            EgdsButton egdsButton = choosePhotoSheet.getTakePhotoButton().getUniversalProfileButtonFragment().getButton().getEgdsButton();
            EgdsButton.Icon icon3 = egdsButton.getIcon();
            int iM195970k = C62963h.m195970k((icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getToken(), "icon__", C18515R.drawable.icon__camera_alt, interfaceC3048aMo12172C, 48, 0);
            EgdsButton egdsButton2 = choosePhotoSheet.getSelectImageButton().getUniversalProfileButtonFragment().getButton().getEgdsButton();
            EgdsButton.Icon icon4 = egdsButton2.getIcon();
            int iM195970k2 = C62963h.m195970k((icon4 == null || (icon = icon4.getIcon()) == null) ? null : icon.getToken(), "icon__", C18515R.drawable.icon__photo_library, interfaceC3048aMo12172C, 48, 0);
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            int i17 = i15;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7561E, c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m191445O(title, interfaceC3048aMo12172C, 0);
            String primary = egdsButton.getPrimary();
            if (primary == null) {
                primary = String.valueOf(C9139R.string.take_photo_text_button);
            }
            String str = primary;
            String primary2 = egdsButton2.getPrimary();
            if (primary2 == null) {
                primary2 = String.valueOf(C9139R.string.select_photo_text_button);
            }
            int i18 = i17 & WebSocketProtocol.PAYLOAD_SHORT;
            int i19 = C21024h.f72527c;
            int i24 = i17 << 9;
            m191441K(context, uri, iM195970k, str, iM195970k2, primary2, permissionLauncher, cameraLauncher, galleryLauncher, interfaceC3048aMo12172C, i18 | (i19 << 18) | (3670016 & i24) | (i19 << 21) | (29360128 & i24) | (i19 << 24) | (234881024 & i24));
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61314u1.m191468t(context, uri, choosePhotoSheet, permissionLauncher, cameraLauncher, galleryLauncher, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m191468t(Context context, Uri uri, UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment, C21024h c21024h, C21024h c21024h2, C21024h c21024h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191467s(context, uri, universalProfileChoosePhotoSheetFragment, c21024h, c21024h2, c21024h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m191469u(@NotNull final UniversalProfileChoosePhotoSheetFragment choosePhotoSheet, @NotNull final Function1<? super EnumC61329x1, Unit> onPermissionDenied, @NotNull final Function1<? super Uri, Unit> onUriReceived, @NotNull final C20475j bottomSheetDialogHelper, @NotNull final Function0<Unit> onClosed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(choosePhotoSheet, "choosePhotoSheet");
        Intrinsics.checkNotNullParameter(onPermissionDenied, "onPermissionDenied");
        Intrinsics.checkNotNullParameter(onUriReceived, "onUriReceived");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(onClosed, "onClosed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1078260857);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(choosePhotoSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPermissionDenied) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUriReceived) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClosed) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1078260857, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ChooseFromGalleryAndCameraBottomSheet (ChooseFromGalleryAndCameraBottomSheet.kt:64)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                C87004d.m273024e(new AbstractC7990d.c(true, C76975c.m241308e(-154401153, true, new a(choosePhotoSheet, onPermissionDenied, onUriReceived, bottomSheetDialogHelper), interfaceC3048aMo12172C, 54)), C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), c2738f2M10779j, true, false, true, null, interfaceC3048aMo12172C, 224304 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 64);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                onClosed.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61314u1.m191470v(choosePhotoSheet, onPermissionDenied, onUriReceived, bottomSheetDialogHelper, onClosed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m191470v(UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment, Function1 function1, Function1 function12, C20475j c20475j, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191469u(universalProfileChoosePhotoSheetFragment, function1, function12, c20475j, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c5  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191471w(@org.jetbrains.annotations.NotNull final p222ey.UniversalProfileChoosePhotoSheetFragment r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.EnumC61329x1, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super android.net.Uri, kotlin.Unit> r19, kotlin.C20475j r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C61314u1.m191471w(ey.w1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, cq1.j, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m191472x(Uri uri, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m191433C(interfaceC53449i1, uri);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m191473y(UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment, Function1 function1, Function1 function12, C20475j c20475j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws IOException {
        m191471w(universalProfileChoosePhotoSheetFragment, function1, function12, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Uri m191474z(InterfaceC53449i1<Uri> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }
}
