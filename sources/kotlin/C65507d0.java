package kotlin;

import a03.C0083j;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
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
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import coil.compose.AsyncImagePainter;
import coil.compose.C8509h;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import ge.EgdsButton;
import java.util.List;
import java.util.Map;
import k22.InterfaceC38625d;
import ke.Image;
import kotlin.C36723b4;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p255g.C28648c;
import p255g.C28657l;
import p307i2.C33519j;
import p378kc.AffiliateVideoUploadButton;
import p378kc.AffiliateVideoUploadDialog;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesOpenNativeSettingsAction;
import p378kc.AffiliatesSelectVideoAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesSubmitVideoSuccessResponse;
import p378kc.AffiliatesText;
import p378kc.AffiliatesVideoUploadHomeScreenFragment;
import p378kc.AffiliatesVideoUploadSuccessResponseFragment;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.AbstractC68185j;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateUploadVideoBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\u000e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0013\u001aE\u0010\u001d\u001a\u00020\u00052\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001f\u0010 \u001aA\u0010&\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050#2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050#H\u0001¢\u0006\u0004\b&\u0010'\u001a/\u0010-\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b-\u0010.\u001a3\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0014\u0010/\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00050#H\u0007¢\u0006\u0004\b0\u00101\u001aE\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u00152\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00050#H\u0007¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b6\u00107¨\u0006C²\u0006\u0010\u00108\u001a\u0004\u0018\u00010\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0010098\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010=\u001a\u00020<8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010?\u001a\u0004\u0018\u00010>8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010B\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkc/lw;", "successResponseFragment", "Ljj1/b4;", "affiliateViewModel", "Lkotlin/Function0;", "", "onDismiss", "C", "(Lkc/lw;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroid/graphics/Bitmap;", "thumbnail", "", "showFullBleedImage", "isOfTypeMov", "B0", "(Landroid/graphics/Bitmap;ZZLkc/lw;Landroidx/compose/runtime/a;I)V", "", "imageUrl", "k0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "n0", "Ld/h;", "Landroid/net/Uri;", "galleryLauncher", "Lkc/yv;", "affiliatesVideoUploadHomeScreenFragment", "Landroid/content/Context;", "context", "resetValidationErrors", "p0", "(Ld/h;Lkc/yv;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "i0", "(Lkc/yv;Landroidx/compose/runtime/a;I)V", "Lkc/yv$g;", "permissionDeniedFragment", "Lkotlin/Function1;", "onCancel", "onSettings", "d0", "(Lkc/yv$g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lxb3/a;", C20314k.a.f69536h, "onClick", "b0", "(Landroidx/compose/ui/Modifier;Lxb3/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onResult", "H0", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ld/h;", "Lrj1/i3;", "onPermissionDenied", "J0", "(Ld/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ld/h;", "G0", "(Landroid/content/Context;)V", "selectedVideoUri", "", "validationErrors", "heading", "Lrj1/l3;", "screenType", "", "validationFailureFragment", "showBackIcon", "isVideoRequirementsDialogVisible", "showDialog", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.d0 */
/* loaded from: classes18.dex */
public final class C65507d0 {

    /* compiled from: AffiliateUploadVideoBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoBottomSheetKt$BottomSheetContent$1$1", m123675f = "AffiliateUploadVideoBottomSheet.kt", m123676l = {177}, m123677m = "invokeSuspend")
    /* renamed from: rj1.d0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f262510d;

        /* renamed from: e */
        public final /* synthetic */ C65590v1 f262511e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<EnumC65550l3> f262512f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262513g;

        /* compiled from: AffiliateUploadVideoBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: rj1.d0$a$a, reason: collision with other inner class name */
        public static final class C90097a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<EnumC65550l3> f262514d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f262515e;

            public C90097a(InterfaceC53449i1<EnumC65550l3> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
                this.f262514d = interfaceC53449i1;
                this.f262515e = interfaceC53449i12;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AffiliateUploadVideo affiliateUploadVideo, Continuation<? super Unit> continuation) {
                if (affiliateUploadVideo.getError() != null) {
                    C65507d0.m204886I(this.f262514d, EnumC65550l3.f262636e);
                }
                if (affiliateUploadVideo.getSubmitVideoSuccessResponse() != null) {
                    C65507d0.m204896P(this.f262515e, false);
                    C65507d0.m204886I(this.f262514d, EnumC65550l3.f262638g);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C65590v1 c65590v1, InterfaceC53449i1<EnumC65550l3> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f262511e = c65590v1;
            this.f262512f = interfaceC53449i1;
            this.f262513g = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f262511e, this.f262512f, this.f262513g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f262510d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AffiliateUploadVideo> uiState = this.f262511e.getUiState();
                C90097a c90097a = new C90097a(this.f262512f, this.f262513g);
                this.f262510d = 1;
                if (uiState.collect(c90097a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliateUploadVideoBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj1.d0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f262516a;

        static {
            int[] iArr = new int[EnumC65550l3.values().length];
            try {
                iArr[EnumC65550l3.f262637f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC65550l3.f262635d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC65550l3.f262636e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC65550l3.f262638g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f262516a = iArr;
        }
    }

    /* renamed from: A0 */
    public static final Unit m204871A0(C21024h c21024h, AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment, Context context, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204938p0(c21024h, affiliatesVideoUploadHomeScreenFragment, context, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final void m204873B0(final Bitmap bitmap, final boolean z14, final boolean z15, final AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        AffiliatesVideoUploadSuccessResponseFragment.ThumbnailPlaceHolderImage thumbnailPlaceHolderImage;
        Image image;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-977828722);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bitmap) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesVideoUploadSuccessResponseFragment) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-977828722, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.ThumbnailSection (AffiliateUploadVideoBottomSheet.kt:288)");
            }
            String strM120543g = (affiliatesVideoUploadSuccessResponseFragment == null || (thumbnailPlaceHolderImage = affiliatesVideoUploadSuccessResponseFragment.getThumbnailPlaceHolderImage()) == null || (image = thumbnailPlaceHolderImage.getImage()) == null) ? null : image.m120543g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(-53952575);
                m204934n0(strM120543g, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                companion = companion2;
            } else if (bitmap != null) {
                interfaceC3048aMo12172C.mo12271u(-53829908);
                InterfaceC3155b1 interfaceC3155b1M13343c = C3177h.m13343c(bitmap);
                Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(C2043r1.m7557A(C2043r1.m7574i(companion2, C42759h.m134762p(Constants.SWIPE_THRESHOLD_VELOCITY)), C42759h.m134762p(150)), C2329e.m8720d(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b))), "uploadVideoThumbnail");
                interfaceC3048aMo12172C.mo12271u(-1387197103);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: rj1.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C65507d0.m204875C0((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                companion = companion2;
                ImageKt.m6660b(interfaceC3155b1M13343c, null, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), null, InterfaceC3323l.INSTANCE.m14103a(), 0.0f, null, 0, interfaceC3048aMo12172C, 24624, 232);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                companion = companion2;
                interfaceC3048aMo12172C.mo12271u(-53361901);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(-1387193616);
            if (z14) {
                Modifier.Companion companion5 = companion;
                Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(C2043r1.m7589x(companion5, C42759h.m134762p(150), C42759h.m134762p(Constants.SWIPE_THRESHOLD_VELOCITY)), C2329e.m8720d(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b))), Color.m13120n(Color.INSTANCE.m13139i(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12804g(), interfaceC3048aMo12172C, 48);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion5);
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(companion5, "uploadVideoLoadingSpinner"), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j | 48, 4);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65507d0.m204877D0(bitmap, z14, z15, affiliatesVideoUploadSuccessResponseFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final void m204874C(@NotNull AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, @NotNull final C36723b4 affiliateViewModel, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Context context;
        Object obj;
        AbstractC74583o abstractC74583o;
        String strM115501a;
        final InterfaceC53449i1 interfaceC53449i1;
        final InterfaceC53449i1 interfaceC53449i12;
        InterfaceC53449i1 interfaceC53449i13;
        Context context2;
        AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment;
        Object obj2;
        InterfaceC53449i1 interfaceC53449i14;
        InterfaceC53449i1 interfaceC53449i15;
        final C36723b4 c36723b4;
        InterfaceC3048a interfaceC3048a2;
        final AffiliatesVideoUploadSuccessResponseFragment successResponseFragment = affiliatesVideoUploadSuccessResponseFragment;
        Intrinsics.checkNotNullParameter(successResponseFragment, "successResponseFragment");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1977932504);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(successResponseFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c36723b4 = affiliateViewModel;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1977932504, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.BottomSheetContent (AffiliateUploadVideoBottomSheet.kt:96)");
            }
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            Context context3 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC74583o abstractC74583o2 = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            final String pointOfSaleUrl = ((InterfaceC74571c) interfaceC3048aMo12172C.mo12231e(C66903q.m209710I())).getPointOfSaleUrl();
            final C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048aMo12172C, 0);
            final C0083j c0083jM209696u2 = C66892f0.m209696u(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(789435010);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context3) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E) | interfaceC3048aMo12172C.mo12268t(pointOfSaleUrl) | interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) | interfaceC3048aMo12172C.mo12203Q(c0083jM209696u) | interfaceC3048aMo12172C.mo12203Q(c0083jM209696u2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                context = context3;
                abstractC74583o = abstractC74583o2;
                obj = new Function0() { // from class: rj1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204876D(context, contextInputM209675E, pointOfSaleUrl, affiliateViewModel, c0083jM209696u, c0083jM209696u2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                context = context3;
                obj = objMo12199O;
                abstractC74583o = abstractC74583o2;
            }
            Function0 function0 = (Function0) obj;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-622425089);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-1398205696);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C65602y1.f262828d;
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            final Context context4 = context;
            String str = (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 6);
            C65598x1 c65598x1 = new C65598x1(function0);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C65590v1.class), interfaceC4101i1M258235a, str, c65598x1, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12262r();
            final C65590v1 c65590v1 = (C65590v1) abstractC4086d1M258242e;
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c65590v1.getUiState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(789450179);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(789452134);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i17 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(789454412);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            final InterfaceC53449i1 interfaceC53449i18 = (InterfaceC53449i1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(789456571);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            final InterfaceC53449i1 interfaceC53449i19 = (InterfaceC53449i1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            Uri uriM204897Q = m204897Q(interfaceC53449i16);
            if (uriM204897Q != null) {
                InterfaceC38625d.Companion companion2 = InterfaceC38625d.INSTANCE;
                ContentResolver contentResolver = context4.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                strM115501a = companion2.m115501a(uriM204897Q, contentResolver);
            } else {
                strM115501a = null;
            }
            String strValueOf = String.valueOf(strM115501a);
            interfaceC3048aMo12172C.mo12271u(789462059);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = C53513x2.m167685f(EnumC65550l3.f262635d, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            InterfaceC53449i1 interfaceC53449i110 = (InterfaceC53449i1) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(789464318);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            final InterfaceC53449i1 interfaceC53449i111 = (InterfaceC53449i1) objMo12199O8;
            interfaceC3048aMo12172C.mo12262r();
            final AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment2 = successResponseFragment.getHomeScreen().getAffiliatesVideoUploadHomeScreenFragment();
            interfaceC3048aMo12172C.mo12271u(789470243);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            final InterfaceC53449i1 interfaceC53449i112 = (InterfaceC53449i1) objMo12199O9;
            interfaceC3048aMo12172C.mo12262r();
            String navigationTitle = successResponseFragment.getHomeScreen().getAffiliatesVideoUploadHomeScreenFragment().getNavigationBar().getAffiliatesNavigationBarFragment().getNavigationTitle();
            interfaceC3048aMo12172C.mo12271u(789479835);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(context4) | interfaceC3048aMo12172C.mo12203Q(affiliatesVideoUploadHomeScreenFragment2);
            Object objMo12199O10 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O10 == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i110;
                objMo12199O10 = new Function1() { // from class: rj1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return C65507d0.m204894N(context4, affiliatesVideoUploadHomeScreenFragment2, interfaceC53449i16, interfaceC53449i111, interfaceC53449i17, interfaceC53449i18, interfaceC53449i1, interfaceC53449i19, interfaceC53449i112, (Uri) obj3);
                    }
                };
                interfaceC53449i12 = interfaceC53449i18;
                interfaceC53449i13 = interfaceC53449i112;
                context2 = context4;
                affiliatesVideoUploadHomeScreenFragment = affiliatesVideoUploadHomeScreenFragment2;
                interfaceC53449i16 = interfaceC53449i16;
                interfaceC53449i111 = interfaceC53449i111;
                interfaceC53449i17 = interfaceC53449i17;
                interfaceC3048aMo12172C.mo12187I(objMo12199O10);
            } else {
                interfaceC53449i1 = interfaceC53449i110;
                interfaceC53449i13 = interfaceC53449i112;
                affiliatesVideoUploadHomeScreenFragment = affiliatesVideoUploadHomeScreenFragment2;
                interfaceC53449i12 = interfaceC53449i18;
                context2 = context4;
            }
            interfaceC3048aMo12172C.mo12262r();
            C21024h<String, Uri> c21024hM204885H0 = m204885H0((Function1) objMo12199O10, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(789513374);
            Object objMo12199O11 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O11 == companion.m12453a()) {
                objMo12199O11 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O11);
            }
            final InterfaceC53449i1 interfaceC53449i113 = (InterfaceC53449i1) objMo12199O11;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(789515734);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c65590v1);
            Object objMo12199O12 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O12 == companion.m12453a()) {
                final InterfaceC53449i1 interfaceC53449i114 = interfaceC53449i16;
                final InterfaceC53449i1 interfaceC53449i115 = interfaceC53449i17;
                final InterfaceC53449i1 interfaceC53449i116 = interfaceC53449i1;
                final InterfaceC53449i1 interfaceC53449i117 = interfaceC53449i12;
                obj2 = new Function0() { // from class: rj1.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204898R(c65590v1, interfaceC53449i116, interfaceC53449i115, interfaceC53449i114, interfaceC53449i111, interfaceC53449i117, interfaceC53449i113);
                    }
                };
                interfaceC53449i14 = interfaceC53449i116;
                interfaceC53449i15 = interfaceC53449i113;
                interfaceC53449i17 = interfaceC53449i115;
                interfaceC53449i16 = interfaceC53449i114;
                interfaceC3048aMo12172C.mo12187I(obj2);
            } else {
                obj2 = objMo12199O12;
                interfaceC53449i15 = interfaceC53449i113;
                interfaceC53449i14 = interfaceC53449i1;
            }
            Function0 function02 = (Function0) obj2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(789535498);
            Object objMo12199O13 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O13 == companion.m12453a()) {
                objMo12199O13 = new Function0() { // from class: rj1.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204899S(interfaceC53449i12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O13);
            }
            Function0 function03 = (Function0) objMo12199O13;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(789538080);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(c65590v1);
            final AbstractC74583o abstractC74583o3 = abstractC74583o;
            Object objMo12199O14 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O14 == companion.m12453a()) {
                objMo12199O14 = new a(c65590v1, interfaceC53449i14, interfaceC53449i15, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O14);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O14, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion4.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC53449i1 interfaceC53449i118 = interfaceC53449i15;
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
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
            InterfaceC53449i1 interfaceC53449i119 = interfaceC53449i12;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EnumC65550l3 enumC65550l3M204884H = m204884H(interfaceC53449i14);
            boolean zM204895O = m204895O(interfaceC53449i118);
            AffiliatesSubmitVideoSuccessResponse submitVideoSuccessResponse = ((AffiliateUploadVideo) interfaceC53426d3M242495c.getValue()).getSubmitVideoSuccessResponse();
            interfaceC3048aMo12172C.mo12271u(-478552819);
            int i16 = i15 & 896;
            boolean z14 = i16 == 256;
            Object objMo12199O15 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O15 == companion.m12453a()) {
                objMo12199O15 = new Function0() { // from class: rj1.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204901U(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O15);
            }
            interfaceC3048aMo12172C.mo12262r();
            Context context5 = context2;
            int i17 = i15;
            final InterfaceC53449i1 interfaceC53449i120 = interfaceC53449i14;
            c36723b4 = affiliateViewModel;
            C65528h1.m205017H(enumC65550l3M204884H, zM204895O, affiliatesVideoUploadSuccessResponseFragment, submitVideoSuccessResponse, navigationTitle, function02, (Function0) objMo12199O15, interfaceC3048aMo12172C, (i15 << 6) & 896);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            int i18 = b.f262516a[m204884H(interfaceC53449i120).ordinal()];
            if (i18 == 1) {
                interfaceC3048a2 = interfaceC3048a3;
                interfaceC3048a2.mo12271u(-1948212935);
                successResponseFragment = affiliatesVideoUploadSuccessResponseFragment;
                C65574r1.m205111c(m204905Y(interfaceC53449i17), m204897Q(interfaceC53449i16), strValueOf, (AffiliateUploadVideo) interfaceC53426d3M242495c.getValue(), successResponseFragment, m204888J(interfaceC53449i111), interfaceC3048a2, (i17 << 12) & 57344);
                interfaceC3048a2.mo12262r();
            } else if (i18 != 2) {
                if (i18 == 3) {
                    interfaceC3048a3.mo12271u(-1949200130);
                    m204896P(interfaceC53449i118, true);
                    interfaceC3048a3.mo12271u(-478517157);
                    boolean zMo12203Q5 = interfaceC3048a3.mo12203Q(c65590v1) | interfaceC3048a3.mo12203Q(abstractC74583o3);
                    Object objMo12199O16 = interfaceC3048a3.mo12199O();
                    if (zMo12203Q5 || objMo12199O16 == companion.m12453a()) {
                        final InterfaceC53449i1 interfaceC53449i121 = interfaceC53449i111;
                        objMo12199O16 = new Function0() { // from class: rj1.y
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C65507d0.m204902V(interfaceC53449i16, c65590v1, abstractC74583o3, interfaceC53449i17, interfaceC53449i121, interfaceC53449i120);
                            }
                        };
                        interfaceC53449i111 = interfaceC53449i121;
                        interfaceC3048a3.mo12187I(objMo12199O16);
                    }
                    interfaceC3048a3.mo12262r();
                    C90438y2.m205173e((Function0) objMo12199O16, m204905Y(interfaceC53449i17), (AffiliateUploadVideo) interfaceC53426d3M242495c.getValue(), m204897Q(interfaceC53449i16), strValueOf, affiliatesVideoUploadSuccessResponseFragment, m204888J(interfaceC53449i111), interfaceC3048a3, (i17 << 15) & 458752);
                    interfaceC3048a3 = interfaceC3048a3;
                    interfaceC3048a3.mo12262r();
                } else {
                    if (i18 != 4) {
                        interfaceC3048a3.mo12271u(-478547204);
                        interfaceC3048a3.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a3.mo12271u(-1947822738);
                    AffiliatesSubmitVideoSuccessResponse submitVideoSuccessResponse2 = ((AffiliateUploadVideo) interfaceC53426d3M242495c.getValue()).getSubmitVideoSuccessResponse();
                    if (submitVideoSuccessResponse2 != null) {
                        Modifier modifierM6667f = ScrollKt.m6667f(companion3, ScrollKt.m6664c(0, interfaceC3048a3, 0, 1), false, null, false, 14, null);
                        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048a3, 0);
                        int iM167445a3 = C53447i.m167445a(interfaceC3048a3, 0);
                        InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a3.mo12239i();
                        Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a3, modifierM6667f);
                        Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
                        if (interfaceC3048a3.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a3.mo12250n();
                        if (interfaceC3048a3.getInserting()) {
                            interfaceC3048a3.mo12213V(function0M14357a3);
                        } else {
                            interfaceC3048a3.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a3);
                        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion5.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
                        if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                            interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                            interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
                        Bitmap bitmapM204905Y = m204905Y(interfaceC53449i17);
                        boolean zM204888J = m204888J(interfaceC53449i111);
                        interfaceC3048a3.mo12271u(1174432395);
                        boolean z15 = i16 == 256;
                        Object objMo12199O17 = interfaceC3048a3.mo12199O();
                        if (z15 || objMo12199O17 == companion.m12453a()) {
                            objMo12199O17 = new Function0() { // from class: rj1.z
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C65507d0.m204903W(onDismiss);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O17);
                        }
                        interfaceC3048a3.mo12262r();
                        C65515e3.m204973f(submitVideoSuccessResponse2, bitmapM204905Y, strValueOf, zM204888J, affiliatesVideoUploadSuccessResponseFragment, (Function0) objMo12199O17, interfaceC3048a3, (i17 << 12) & 57344);
                        interfaceC3048a3.mo12244l();
                    }
                    interfaceC3048a3.mo12262r();
                }
                successResponseFragment = affiliatesVideoUploadSuccessResponseFragment;
                interfaceC3048a2 = interfaceC3048a3;
            } else {
                interfaceC3048a3.mo12271u(-1950076221);
                Modifier modifierM6667f2 = ScrollKt.m6667f(companion3, ScrollKt.m6664c(0, interfaceC3048a3, 0, 1), false, null, false, 14, null);
                InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048a3, 0);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a3, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a3.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a3, modifierM6667f2);
                Function0<InterfaceC3377c> function0M14357a4 = companion5.m14357a();
                if (interfaceC3048a3.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a3.mo12250n();
                if (interfaceC3048a3.getInserting()) {
                    interfaceC3048a3.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a3.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a3);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion5.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion5.m14362f());
                C18452r.m46347a(C1882e.m6778d(companion3, C18516a.f60310a.m47271Ug(interfaceC3048a3, C18516a.f60311b), null, 2, null), interfaceC3048a3, 0);
                m204928k0(affiliatesVideoUploadHomeScreenFragment.getProductImage().getImage().m120543g(), interfaceC3048a3, 0);
                interfaceC3048a2 = interfaceC3048a3;
                C65524g2.m204998c(m204880F(interfaceC53449i19), m204908a0(interfaceC53449i119), c21024hM204885H0, affiliatesVideoUploadHomeScreenFragment, context5, m204897Q(interfaceC53449i16), m204892L(interfaceC53449i13), function03, interfaceC3048a2, (C21024h.f72527c << 6) | 12582912);
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
                successResponseFragment = affiliatesVideoUploadSuccessResponseFragment;
            }
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C65507d0.m204904X(successResponseFragment, c36723b4, onDismiss, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: C0 */
    public static final Unit m204875C0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final AbstractC4086d1 m204876D(Context context, ContextInput contextInput, String str, C36723b4 c36723b4, C0083j c0083j, C0083j c0083j2) {
        return new C65590v1(context, contextInput, str, c36723b4, c0083j, c0083j2);
    }

    /* renamed from: D0 */
    public static final Unit m204877D0(Bitmap bitmap, boolean z14, boolean z15, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204873B0(bitmap, z14, z15, affiliatesVideoUploadSuccessResponseFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m204878E(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: F */
    public static final String m204880F(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: G */
    public static final void m204882G(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: G0 */
    public static final void m204883G0(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        context.startActivity(intent);
    }

    /* renamed from: H */
    public static final EnumC65550l3 m204884H(InterfaceC53449i1<EnumC65550l3> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    @NotNull
    /* renamed from: H0 */
    public static final C21024h<String, Uri> m204885H0(@NotNull final Function1<? super Uri, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(606130275);
        if (C3049b.m12463J()) {
            C3049b.m12472S(606130275, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.setupGalleryLauncher (AffiliateUploadVideoBottomSheet.kt:524)");
        }
        C28648c c28648c = new C28648c();
        interfaceC3048a.mo12271u(-118084598);
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(onResult)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: rj1.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C65507d0.m204887I0(onResult, (Uri) obj);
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

    /* renamed from: I */
    public static final void m204886I(InterfaceC53449i1<EnumC65550l3> interfaceC53449i1, EnumC65550l3 enumC65550l3) {
        interfaceC53449i1.setValue(enumC65550l3);
    }

    /* renamed from: I0 */
    public static final Unit m204887I0(Function1 function1, Uri uri) {
        function1.invoke(uri);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final boolean m204888J(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    @NotNull
    /* renamed from: J0 */
    public static final C21024h<String, Boolean> m204889J0(@NotNull final C21024h<String, Uri> galleryLauncher, @NotNull final Function1<? super EnumC65535i3, Unit> onPermissionDenied, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(galleryLauncher, "galleryLauncher");
        Intrinsics.checkNotNullParameter(onPermissionDenied, "onPermissionDenied");
        interfaceC3048a.mo12271u(-1950301963);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1950301963, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.setupGalleryPermissionLauncher (AffiliateUploadVideoBottomSheet.kt:534)");
        }
        C28657l c28657l = new C28657l();
        interfaceC3048a.mo12271u(-506498052);
        boolean z14 = true;
        boolean z15 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12203Q(galleryLauncher)) || (i14 & 6) == 4;
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(onPermissionDenied)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean z16 = z15 | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: rj1.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C65507d0.m204891K0(galleryLauncher, onPermissionDenied, ((Boolean) obj).booleanValue());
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

    /* renamed from: K */
    public static final void m204890K(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: K0 */
    public static final Unit m204891K0(C21024h c21024h, Function1 function1, boolean z14) {
        if (z14) {
            c21024h.m77483a("video/*");
        } else {
            function1.invoke(EnumC65535i3.f262577d);
        }
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Object m204892L(InterfaceC53449i1<Object> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: M */
    public static final void m204893M(InterfaceC53449i1<Object> interfaceC53449i1, Object obj) {
        interfaceC53449i1.setValue(obj);
    }

    /* renamed from: N */
    public static final Unit m204894N(Context context, AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, InterfaceC53449i1 interfaceC53449i15, InterfaceC53449i1 interfaceC53449i16, InterfaceC53449i1 interfaceC53449i17, Uri uri) {
        m204900T(interfaceC53449i1, uri);
        if (uri != null) {
            Map<String, Object> mapM205119d = C65578s1.m205119d(uri, context, affiliatesVideoUploadHomeScreenFragment.m120213c(), affiliatesVideoUploadHomeScreenFragment.getMultiValidationFailureError());
            if (mapM205119d.isEmpty()) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                m204890K(interfaceC53449i12, C41405k.m130420y(string, ".mov", true));
                if (!m204888J(interfaceC53449i12)) {
                    m204906Z(interfaceC53449i13, C65578s1.m205117b(context, uri));
                }
                m204878E(interfaceC53449i14, C41063f.m123527n());
                if (m204888J(interfaceC53449i12) || m204905Y(interfaceC53449i13) != null) {
                    m204886I(interfaceC53449i15, EnumC65550l3.f262636e);
                }
            } else {
                Object obj = mapM205119d.get("heading");
                String str = obj instanceof String ? (String) obj : null;
                if (str == null) {
                    str = "";
                }
                m204882G(interfaceC53449i16, str);
                Object obj2 = mapM205119d.get("errors");
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                m204878E(interfaceC53449i14, C41062e.m123518e(str2 != null ? str2 : ""));
                m204893M(interfaceC53449i17, mapM205119d.get("fragments"));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final boolean m204895O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P */
    public static final void m204896P(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q */
    public static final Uri m204897Q(InterfaceC53449i1<Uri> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: R */
    public static final Unit m204898R(C65590v1 c65590v1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, InterfaceC53449i1 interfaceC53449i15, InterfaceC53449i1 interfaceC53449i16) {
        if (m204884H(interfaceC53449i1) != EnumC65550l3.f262637f) {
            m204906Z(interfaceC53449i12, null);
            m204900T(interfaceC53449i13, null);
            m204890K(interfaceC53449i14, false);
        }
        m204878E(interfaceC53449i15, C41063f.m123527n());
        m204896P(interfaceC53449i16, false);
        m204886I(interfaceC53449i1, b.f262516a[m204884H(interfaceC53449i1).ordinal()] == 1 ? EnumC65550l3.f262636e : EnumC65550l3.f262635d);
        if (m204884H(interfaceC53449i1) == EnumC65550l3.f262635d || m204884H(interfaceC53449i1) == EnumC65550l3.f262636e) {
            c65590v1.m205164y3();
        }
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m204899S(InterfaceC53449i1 interfaceC53449i1) {
        m204878E(interfaceC53449i1, C41063f.m123527n());
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m204900T(InterfaceC53449i1<Uri> interfaceC53449i1, Uri uri) {
        interfaceC53449i1.setValue(uri);
    }

    /* renamed from: U */
    public static final Unit m204901U(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m204902V(InterfaceC53449i1 interfaceC53449i1, C65590v1 c65590v1, AbstractC74583o abstractC74583o, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14) {
        Uri uriM204897Q = m204897Q(interfaceC53449i1);
        if (uriM204897Q != null) {
            c65590v1.m205164y3();
            c65590v1.m205162v3(uriM204897Q, m204905Y(interfaceC53449i12), m204888J(interfaceC53449i13), C65555m3.m205073a(abstractC74583o));
        }
        m204886I(interfaceC53449i14, EnumC65550l3.f262637f);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m204903W(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m204904X(AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, C36723b4 c36723b4, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204874C(affiliatesVideoUploadSuccessResponseFragment, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Bitmap m204905Y(InterfaceC53449i1<Bitmap> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: Z */
    public static final void m204906Z(InterfaceC53449i1<Bitmap> interfaceC53449i1, Bitmap bitmap) {
        interfaceC53449i1.setValue(bitmap);
    }

    /* renamed from: a0 */
    public static final List<String> m204908a0(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: b0 */
    public static final void m204910b0(Modifier modifier, @NotNull final EGDSButtonAttributes attributes, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1598272121);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(attributes) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1598272121, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.DialogButton (AffiliateUploadVideoBottomSheet.kt:509)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            EGDSButtonKt.m45617f(attributes, onClick, C2043r1.m7573h(C1998d1.m7352o(modifier3, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48136D5(interfaceC3048aMo12172C, i18), 2, null), 0.0f, 1, null), null, interfaceC3048aMo12172C, (i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65507d0.m204912c0(modifier2, attributes, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m204912c0(Modifier modifier, EGDSButtonAttributes eGDSButtonAttributes, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204910b0(modifier, eGDSButtonAttributes, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m204914d0(final AffiliatesVideoUploadHomeScreenFragment.PermissionDeniedDialog permissionDeniedDialog, @NotNull final Function1<? super Boolean, Unit> onCancel, @NotNull final Function1<? super Boolean, Unit> onSettings, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliateVideoUploadDialog affiliateVideoUploadDialog;
        AffiliateVideoUploadDialog.SecondaryButton secondaryButton;
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Button button;
        EgdsButton egdsButton;
        AffiliateVideoUploadDialog affiliateVideoUploadDialog2;
        AffiliateVideoUploadDialog.PrimaryButton primaryButton;
        AffiliateVideoUploadButton affiliateVideoUploadButton2;
        AffiliateVideoUploadButton.Button button2;
        EgdsButton egdsButton2;
        AffiliateVideoUploadDialog affiliateVideoUploadDialog3;
        List<AffiliateVideoUploadDialog.Content> listM119225a;
        AffiliateVideoUploadDialog.Content content;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        AffiliateVideoUploadDialog affiliateVideoUploadDialog4;
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onSettings, "onSettings");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1130312252);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(permissionDeniedDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCancel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSettings) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1130312252, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.GoToSettingsDialog (AffiliateUploadVideoBottomSheet.kt:464)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String primary = null;
            String title = (permissionDeniedDialog == null || (affiliateVideoUploadDialog4 = permissionDeniedDialog.getAffiliateVideoUploadDialog()) == null) ? null : affiliateVideoUploadDialog4.getTitle();
            String text = (permissionDeniedDialog == null || (affiliateVideoUploadDialog3 = permissionDeniedDialog.getAffiliateVideoUploadDialog()) == null || (listM119225a = affiliateVideoUploadDialog3.m119225a()) == null || (content = (AffiliateVideoUploadDialog.Content) CollectionsKt.m123365x0(listM119225a, 0)) == null || (affiliatesSpannableText = content.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(listM119443b, 0)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            String primary2 = (permissionDeniedDialog == null || (affiliateVideoUploadDialog2 = permissionDeniedDialog.getAffiliateVideoUploadDialog()) == null || (primaryButton = affiliateVideoUploadDialog2.getPrimaryButton()) == null || (affiliateVideoUploadButton2 = primaryButton.getAffiliateVideoUploadButton()) == null || (button2 = affiliateVideoUploadButton2.getButton()) == null || (egdsButton2 = button2.getEgdsButton()) == null) ? null : egdsButton2.getPrimary();
            if (permissionDeniedDialog != null && (affiliateVideoUploadDialog = permissionDeniedDialog.getAffiliateVideoUploadDialog()) != null && (secondaryButton = affiliateVideoUploadDialog.getSecondaryButton()) != null && (affiliateVideoUploadButton = secondaryButton.getAffiliateVideoUploadButton()) != null && (button = affiliateVideoUploadButton.getButton()) != null && (egdsButton = button.getEgdsButton()) != null) {
                primary = egdsButton.getPrimary();
            }
            if (title == null) {
                title = "";
            }
            if (text == null) {
                text = "";
            }
            EnumC46643c enumC46643c = EnumC46643c.f187443d;
            String str = primary2 == null ? "" : primary2;
            interfaceC3048aMo12172C.mo12271u(-2060685045);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(permissionDeniedDialog) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204916e0(onSettings, context, permissionDeniedDialog, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(str, false, (Function0) objMo12199O, 2, null);
            String str2 = primary == null ? "" : primary;
            interfaceC3048aMo12172C.mo12271u(-2060667728);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(permissionDeniedDialog) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: rj1.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204918f0(onCancel, permissionDeniedDialog, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(str2, false, (Function0) objMo12199O2, 2, null)};
            interfaceC3048aMo12172C.mo12271u(-2060656921);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: rj1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204920g0();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46267d(title, text, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 24960);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65507d0.m204922h0(permissionDeniedDialog, onCancel, onSettings, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m204916e0(Function1 function1, Context context, AffiliatesVideoUploadHomeScreenFragment.PermissionDeniedDialog permissionDeniedDialog, InterfaceC74590v interfaceC74590v) {
        AffiliateVideoUploadDialog affiliateVideoUploadDialog;
        AffiliateVideoUploadDialog.PrimaryButton primaryButton;
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Action action;
        AffiliatesOpenNativeSettingsAction affiliatesOpenNativeSettingsAction;
        function1.invoke(Boolean.FALSE);
        m204883G0(context);
        if (permissionDeniedDialog != null && (affiliateVideoUploadDialog = permissionDeniedDialog.getAffiliateVideoUploadDialog()) != null && (primaryButton = affiliateVideoUploadDialog.getPrimaryButton()) != null && (affiliateVideoUploadButton = primaryButton.getAffiliateVideoUploadButton()) != null && (action = affiliateVideoUploadButton.getAction()) != null && (affiliatesOpenNativeSettingsAction = action.getAffiliatesOpenNativeSettingsAction()) != null) {
            C75879b.m237707D(interfaceC74590v, affiliatesOpenNativeSettingsAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m204918f0(Function1 function1, AffiliatesVideoUploadHomeScreenFragment.PermissionDeniedDialog permissionDeniedDialog, InterfaceC74590v interfaceC74590v) {
        AffiliateVideoUploadDialog affiliateVideoUploadDialog;
        AffiliateVideoUploadDialog.SecondaryButton secondaryButton;
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Action action;
        AffiliatesCloseAction affiliatesCloseAction;
        function1.invoke(Boolean.FALSE);
        if (permissionDeniedDialog != null && (affiliateVideoUploadDialog = permissionDeniedDialog.getAffiliateVideoUploadDialog()) != null && (secondaryButton = affiliateVideoUploadDialog.getSecondaryButton()) != null && (affiliateVideoUploadButton = secondaryButton.getAffiliateVideoUploadButton()) != null && (action = affiliateVideoUploadButton.getAction()) != null && (affiliatesCloseAction = action.getAffiliatesCloseAction()) != null) {
            C75879b.m237704C(interfaceC74590v, affiliatesCloseAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m204920g0() {
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m204922h0(AffiliatesVideoUploadHomeScreenFragment.PermissionDeniedDialog permissionDeniedDialog, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204914d0(permissionDeniedDialog, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m204924i0(final AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<AffiliatesVideoUploadHomeScreenFragment.Description> listM120212b;
        AffiliatesVideoUploadHomeScreenFragment.Description description;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        AffiliatesVideoUploadHomeScreenFragment.Heading heading;
        AffiliatesSpannableText affiliatesSpannableText2;
        List<AffiliatesSpannableText.InlineContent> listM119443b2;
        AffiliatesSpannableText.InlineContent inlineContent2;
        AffiliatesText affiliatesText2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-717179544);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesVideoUploadHomeScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-717179544, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.PropertyNameAndDescription (AffiliateUploadVideoBottomSheet.kt:432)");
            }
            String text = null;
            String text2 = (affiliatesVideoUploadHomeScreenFragment == null || (heading = affiliatesVideoUploadHomeScreenFragment.getHeading()) == null || (affiliatesSpannableText2 = heading.getAffiliatesSpannableText()) == null || (listM119443b2 = affiliatesSpannableText2.m119443b()) == null || (inlineContent2 = listM119443b2.get(0)) == null || (affiliatesText2 = inlineContent2.getAffiliatesText()) == null) ? null : affiliatesText2.getText();
            if (affiliatesVideoUploadHomeScreenFragment != null && (listM120212b = affiliatesVideoUploadHomeScreenFragment.m120212b()) != null && (description = (AffiliatesVideoUploadHomeScreenFragment.Description) CollectionsKt.m123365x0(listM120212b, 0)) != null && (affiliatesSpannableText = description.getAffiliatesSpannableText()) != null && (listM119443b = affiliatesSpannableText.m119443b()) != null && (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(listM119443b, 0)) != null && (affiliatesText = inlineContent.getAffiliatesText()) != null) {
                text = affiliatesText.getText();
            }
            String str = text2 == null ? "" : text2;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18465v0.m46468a(str, new AbstractC52073a.f(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99530f(), null, 10, null), C3519q2.m15206a(companion, "uploadVideoPropertyName"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f.f208130f << 3) | 384, 56);
            C18465v0.m46468a(text == null ? "" : text, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(C3519q2.m15206a(companion, "uploadVideoPropertyDescription"), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65507d0.m204926j0(affiliatesVideoUploadHomeScreenFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m204926j0(AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204924i0(affiliatesVideoUploadHomeScreenFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m204928k0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-634680662);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-634680662, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.ShowPropertyImage (AffiliateUploadVideoBottomSheet.kt:332)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str == null ? "" : str, false, null, false, 14, null);
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(200)), 0.0f, 1, null), "uploadVideoPropertyImage");
            interfaceC3048aMo12172C.mo12271u(-1561064895);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: rj1.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65507d0.m204930l0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), null, fillMaxWidth, enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8100);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65507d0.m204932m0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m204930l0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m204932m0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204928k0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m204934n0(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(730473621);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(730473621, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.ShowThumbnailForMovFormats (AffiliateUploadVideoBottomSheet.kt:350)");
            }
            AsyncImagePainter asyncImagePainterM34586a = C8509h.m34586a(str, null, null, null, 0, interfaceC3048aMo12172C, i15 & 14, 30);
            str2 = str;
            ImageKt.m6659a(asyncImagePainterM34586a, "", C3519q2.m15206a(C3080h.m12843a(C2043r1.m7589x(Modifier.INSTANCE, C42759h.m134762p(150), C42759h.m134762p(Constants.SWIPE_THRESHOLD_VELOCITY)), C2329e.m8720d(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b))), "uploadVideoPlaceholderThumbnail"), null, InterfaceC3323l.INSTANCE.m14103a(), 0.0f, null, interfaceC3048aMo12172C, 24624, 104);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65507d0.m204936o0(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m204936o0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204934n0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final void m204938p0(@NotNull final C21024h<String, Uri> galleryLauncher, final AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment, @NotNull final Context context, @NotNull final Function0<Unit> resetValidationErrors, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Button button;
        Intrinsics.checkNotNullParameter(galleryLauncher, "galleryLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resetValidationErrors, "resetValidationErrors");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(303861043);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(galleryLauncher) : interfaceC3048aMo12172C.mo12203Q(galleryLauncher) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesVideoUploadHomeScreenFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(resetValidationErrors) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(303861043, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.SubmitVideoSection (AffiliateUploadVideoBottomSheet.kt:371)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AffiliatesVideoUploadHomeScreenFragment.SelectVideoButton selectVideoButton = affiliatesVideoUploadHomeScreenFragment != null ? affiliatesVideoUploadHomeScreenFragment.getSelectVideoButton() : null;
            interfaceC3048aMo12172C.mo12271u(1044974299);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1044976123);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1044980654);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: rj1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65507d0.m204948u0(interfaceC53449i12, (EnumC65535i3) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 & 14;
            final C21024h<String, Boolean> c21024hM204889J0 = m204889J0(galleryLauncher, (Function1) objMo12199O3, interfaceC3048aMo12172C, C21024h.f72527c | 48 | i16);
            interfaceC3048aMo12172C.mo12271u(1044983245);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: rj1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204950v0(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final Function0 function0 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            m204924i0(affiliatesVideoUploadHomeScreenFragment, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            C65579s2.m205130j(affiliatesVideoUploadHomeScreenFragment != null ? affiliatesVideoUploadHomeScreenFragment.getVideoRequirementsButton() : null, function0, interfaceC3048aMo12172C, 48);
            interfaceC3048aMo12172C.mo12271u(1044994076);
            if (m204940q0(interfaceC53449i1)) {
                AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog videoRequirementsDialog = affiliatesVideoUploadHomeScreenFragment != null ? affiliatesVideoUploadHomeScreenFragment.getVideoRequirementsDialog() : null;
                interfaceC3048aMo12172C.mo12271u(1044999526);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: rj1.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65507d0.m204952w0(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C65579s2.m205134n(videoRequirementsDialog, (Function0) objMo12199O5, interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1045006300);
            EgdsButton egdsButton = (selectVideoButton == null || (affiliateVideoUploadButton = selectVideoButton.getAffiliateVideoUploadButton()) == null || (button = affiliateVideoUploadButton.getButton()) == null) ? null : button.getEgdsButton();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "uploadVideoUploadButton");
            AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340254h);
            AbstractC82436f.Leading leading = new AbstractC82436f.Leading(C18515R.drawable.icon__upload, null, 2, null);
            String primary = egdsButton != null ? egdsButton.getPrimary() : null;
            if (primary == null) {
                primary = "";
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, leading, primary, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(-983514547);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(c21024hM204889J0) | (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(galleryLauncher))) | interfaceC3048aMo12172C.mo12203Q(selectVideoButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O6 == companion.m12453a()) {
                final AffiliatesVideoUploadHomeScreenFragment.SelectVideoButton selectVideoButton2 = selectVideoButton;
                Function0 function02 = new Function0() { // from class: rj1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65507d0.m204954x0(resetValidationErrors, c21024hM204889J0, galleryLauncher, selectVideoButton2, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function02);
                objMo12199O6 = function02;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O6, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            interfaceC3048aMo12172C.mo12262r();
            if (m204944s0(interfaceC53449i12)) {
                AffiliatesVideoUploadHomeScreenFragment.PermissionDeniedDialog permissionDeniedDialog = affiliatesVideoUploadHomeScreenFragment != null ? affiliatesVideoUploadHomeScreenFragment.getPermissionDeniedDialog() : null;
                interfaceC3048aMo12172C.mo12271u(1045041999);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function1() { // from class: rj1.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C65507d0.m204956y0(interfaceC53449i12, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                Function1 function1 = (Function1) objMo12199O7;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1045043636);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O8 == companion.m12453a()) {
                    objMo12199O8 = new Function1() { // from class: rj1.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C65507d0.m204958z0(context, interfaceC53449i12, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O8);
                }
                interfaceC3048aMo12172C.mo12262r();
                m204914d0(permissionDeniedDialog, function1, (Function1) objMo12199O8, interfaceC3048aMo12172C, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65507d0.m204871A0(galleryLauncher, affiliatesVideoUploadHomeScreenFragment, context, resetValidationErrors, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q0 */
    public static final boolean m204940q0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r0 */
    public static final void m204942r0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s0 */
    public static final boolean m204944s0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t0 */
    public static final void m204946t0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u0 */
    public static final Unit m204948u0(InterfaceC53449i1 interfaceC53449i1, EnumC65535i3 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m204946t0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m204950v0(InterfaceC53449i1 interfaceC53449i1) {
        m204942r0(interfaceC53449i1, !m204940q0(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m204952w0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m204954x0(Function0 function0, C21024h c21024h, C21024h c21024h2, AffiliatesVideoUploadHomeScreenFragment.SelectVideoButton selectVideoButton, InterfaceC74590v interfaceC74590v) {
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Action action;
        AffiliatesSelectVideoAction affiliatesSelectVideoAction;
        function0.invoke();
        c21024h2.m77483a("video/*");
        if (selectVideoButton != null && (affiliateVideoUploadButton = selectVideoButton.getAffiliateVideoUploadButton()) != null && (action = affiliateVideoUploadButton.getAction()) != null && (affiliatesSelectVideoAction = action.getAffiliatesSelectVideoAction()) != null) {
            C75879b.m237851t(interfaceC74590v, affiliatesSelectVideoAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m204956y0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m204946t0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m204958z0(Context context, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m204946t0(interfaceC53449i1, false);
        m204883G0(context);
        return Unit.f159932a;
    }
}
