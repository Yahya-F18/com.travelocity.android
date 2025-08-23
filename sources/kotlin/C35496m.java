package kotlin;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.compose.material.C2749h3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import du3.C23268a;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ns1.C55989i;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p163d.C21024h;
import p224f.C26147e;
import p224f.C26148f;
import p255g.C28655j;
import p607t1.C71330i;
import p662v4.C77246a;
import p723x0.C81225c;
import ps1.AbstractC60917a;
import ps1.AttachmentUploadRequest;
import qs1.FileUploadModel;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ur1.C76269p;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AddAttachmentButton.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a=\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001am\u0010\u001b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0013\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aC\u0010#\u001a\u0004\u0018\u00010 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\u001f2\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f\u0018\u00010\u001fH\u0002¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&¨\u0006+²\u0006\u000e\u0010'\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00138\nX\u008a\u0084\u0002²\u0006\u0010\u0010*\u001a\u0004\u0018\u00010 8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lqs1/r;", "fileUploadModel", "Lns1/i;", "attachmentUploadViewModel", "Landroidx/compose/material/h3;", "snackbarHostState", "", "m", "(Lqs1/r;Lns1/i;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "", "G", "(Lns1/i;Landroidx/compose/runtime/a;I)I", "", "isVisible", "Lkotlin/Function0;", "onDismiss", "B", "(ZLandroidx/compose/material/h3;Lqs1/r;Lns1/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "maxSelectableAttachments", "", "", "allowedFileMimeTypes", "allowsImages", "allowsVideos", "Lkotlin/Function1;", "Lps1/d;", "onAttachmentsSelected", "t", "(ZILandroidx/compose/material/h3;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Ld/h;", "Landroid/net/Uri;", "takePhotoLauncher", "cameraPermissionLauncher", "F", "(Landroid/content/Context;Ld/h;Ld/h;)Landroid/net/Uri;", "I", "(Landroid/content/Context;)Landroid/net/Uri;", "isDialogVisible", "Lps1/a;", "attachments", "uri", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: is1.m */
/* loaded from: classes18.dex */
public final class C35496m {

    /* compiled from: AddAttachmentButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentButtonKt$AddAttachmentPickerDialog$1$1$1", m123675f = "AddAttachmentButton.kt", m123676l = {99}, m123677m = "invokeSuspend")
    /* renamed from: is1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135622d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f135623e;

        /* renamed from: f */
        public final /* synthetic */ FileUploadModel f135624f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2749h3 c2749h3, FileUploadModel fileUploadModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f135623e = c2749h3;
            this.f135624f = fileUploadModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f135623e, this.f135624f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f135622d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f135623e;
                String fileCountExceededMessage = this.f135624f.getFileCountExceededMessage();
                this.f135622d = 1;
                if (C2749h3.m10859e(c2749h3, fileCountExceededMessage, null, null, this, 6, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AddAttachmentButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: is1.m$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135625a;

        static {
            int[] iArr = new int[EnumC35467b0.values().length];
            try {
                iArr[EnumC35467b0.f135520h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC35467b0.f135521i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC35467b0.f135519g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f135625a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m105974A(boolean z14, int i14, C2749h3 c2749h3, List list, boolean z15, boolean z16, Function1 function1, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106002t(z14, i14, c2749h3, list, z15, z16, function1, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m105975B(final boolean z14, final C2749h3 c2749h3, final FileUploadModel fileUploadModel, final C55989i c55989i, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1816662993);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(fileUploadModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55989i) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1816662993, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentPickerDialog (AddAttachmentButton.kt:85)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final int iM105980G = m105980G(c55989i, interfaceC3048aMo12172C, (i16 >> 9) & 14);
            List<String> listM196091d = fileUploadModel.m196091d();
            boolean z15 = !fileUploadModel.m196092e().isEmpty();
            boolean z16 = !fileUploadModel.m196093f().isEmpty();
            interfaceC3048aMo12172C.mo12271u(1413315481);
            boolean zMo12283y = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12283y(iM105980G) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(fileUploadModel) | interfaceC3048aMo12172C.mo12203Q(c55989i);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O2 == companion.m12453a()) {
                Function1 function1 = new Function1() { // from class: is1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35496m.m105976C(iM105980G, coroutineScope, c55989i, c2749h3, fileUploadModel, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O2 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            m106002t(z14, iM105980G, c2749h3, listM196091d, z15, z16, (Function1) objMo12199O2, function0, interfaceC3048aMo12172C, (i16 & 14) | ((i16 << 3) & 896) | (29360128 & (i16 << 9)));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35496m.m105978E(z14, c2749h3, fileUploadModel, c55989i, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m105976C(int i14, final InterfaceC84103o0 interfaceC84103o0, C55989i c55989i, final C2749h3 c2749h3, final FileUploadModel fileUploadModel, List attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        if (attachments.size() > i14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2749h3, fileUploadModel, null), 3, null);
        } else {
            c55989i.m174738A3(attachments, new Function1() { // from class: is1.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C35496m.m105977D(interfaceC84103o0, c2749h3, fileUploadModel, (C55989i.b) obj);
                }
            });
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m105977D(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, FileUploadModel fileUploadModel, C55989i.b errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        errorType.m174748b(interfaceC84103o0, c2749h3, fileUploadModel);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m105978E(boolean z14, C2749h3 c2749h3, FileUploadModel fileUploadModel, C55989i c55989i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105975B(z14, c2749h3, fileUploadModel, c55989i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Uri m105979F(Context context, C21024h<Uri, Boolean> c21024h, C21024h<String, Boolean> c21024h2) throws IOException {
        int iCheckSelfPermission = C0149a.checkSelfPermission(context, "android.permission.CAMERA");
        if (c21024h2 != null && iCheckSelfPermission != 0) {
            c21024h2.m77483a("android.permission.CAMERA");
            return null;
        }
        Uri uriM105982I = m105982I(context);
        c21024h.m77483a(uriM105982I);
        return uriM105982I;
    }

    /* renamed from: G */
    public static final int m105980G(C55989i c55989i, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-130808497);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-130808497, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.getRemainingAttachmentsCount (AddAttachmentButton.kt:73)");
        }
        int iM123969g = C41123b.m123969g(10 - m105981H(C77246a.m242495c(c55989i.m174740t3(), null, null, null, interfaceC3048a, 0, 7)).size(), 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iM123969g;
    }

    /* renamed from: H */
    public static final List<AbstractC60917a> m105981H(InterfaceC53426d3<? extends List<? extends AbstractC60917a>> interfaceC53426d3) {
        return (List) interfaceC53426d3.getValue();
    }

    /* renamed from: I */
    public static final Uri m105982I(Context context) throws IOException {
        String str = AttachmentUploadRequest.INSTANCE.m190305b() + ".jpg";
        File fileCreateTempFile = File.createTempFile("JPEG_", FlightsConstants.MINUS_OPERATOR + str, context.getExternalCacheDir());
        FileUploadModel.Companion companion = FileUploadModel.INSTANCE;
        Intrinsics.m123812g(fileCreateTempFile);
        return companion.m196110h(context, fileCreateTempFile, str);
    }

    /* renamed from: m */
    public static final void m105995m(@NotNull FileUploadModel fileUploadModel, @NotNull C55989i c55989i, @NotNull C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final FileUploadModel fileUploadModel2;
        final C55989i attachmentUploadViewModel = c55989i;
        final C2749h3 snackbarHostState = c2749h3;
        Intrinsics.checkNotNullParameter(fileUploadModel, "fileUploadModel");
        Intrinsics.checkNotNullParameter(attachmentUploadViewModel, "attachmentUploadViewModel");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1413034021);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(fileUploadModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentUploadViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackbarHostState) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            fileUploadModel2 = fileUploadModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1413034021, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentButton (AddAttachmentButton.kt:41)");
            }
            interfaceC3048aMo12172C.mo12271u(-1644103087);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM105996n = m105996n(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(-1644094262);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: is1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35496m.m106000r(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = ((i15 >> 3) & 112) | 24576;
            int i17 = i15 << 6;
            m105975B(zM105996n, snackbarHostState, fileUploadModel, attachmentUploadViewModel, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i17 & 7168) | i16 | (i17 & 896));
            fileUploadModel2 = fileUploadModel;
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-1644090265);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(fileUploadModel2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: is1.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35496m.m106001s(fileUploadModel2, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C76269p.m238936j(false, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0, 1);
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null);
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(fileUploadModel2.getButtonIconResource(), fileUploadModel2.getIconContentDescription());
            boolean z14 = ((Boolean) C53493s2.m167614a(c55989i.m174741u3(), Boolean.TRUE, null, interfaceC3048aMo12172C, 48, 2).getValue()).booleanValue() && fileUploadModel2.getEnabled();
            String strM223057b = C71330i.m223057b(C9130R.string.conversation_add_attachment_description, interfaceC3048aMo12172C, 0);
            String iconContentDescription = fileUploadModel2.getIconContentDescription();
            interfaceC3048aMo12172C.mo12271u(-1644074855);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(fileUploadModel2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: is1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35496m.m105997o(fileUploadModel2, interfaceC74590vM234673a, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            attachmentUploadViewModel = c55989i;
            snackbarHostState = c2749h3;
            EGDSButtonKt.m45619h(tertiary, (Function0) objMo12199O4, null, iconOnly, null, strM223057b, false, z14, false, null, iconContentDescription, interfaceC3048aMo12172C, 6, 0, 852);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35496m.m105998p(fileUploadModel2, attachmentUploadViewModel, snackbarHostState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final boolean m105996n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final Unit m105997o(FileUploadModel fileUploadModel, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        fileUploadModel.m196101n(interfaceC74590v);
        m105999q(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m105998p(FileUploadModel fileUploadModel, C55989i c55989i, C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m105995m(fileUploadModel, c55989i, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m105999q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: r */
    public static final Unit m106000r(InterfaceC53449i1 interfaceC53449i1) {
        m105999q(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m106001s(FileUploadModel fileUploadModel, InterfaceC74590v interfaceC74590v) {
        fileUploadModel.m196102o(interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m106002t(final boolean z14, final int i14, final C2749h3 c2749h3, final List<String> list, final boolean z15, final boolean z16, Function1<? super List<AttachmentUploadRequest>, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        Function1<? super List<AttachmentUploadRequest>, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(608890456);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z16) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 8388608 : 4194304;
        }
        int i18 = i16;
        if ((4793491 & i18) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(608890456, i18, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLauncherMenu (AddAttachmentButton.kt:120)");
            }
            C35504q c35504q = C35504q.f135656a;
            int i19 = (i18 >> 6) & 14;
            int i24 = i19 | 3072 | (i18 & 112) | ((i18 >> 12) & 896);
            int i25 = i17;
            final C21024h<C26147e, List<Uri>> c21024hM106049i = c35504q.m106049i(c2749h3, i25, function1, interfaceC3048aMo12172C, i24);
            final C21024h<String[], List<Uri>> c21024hM106048h = c35504q.m106048h(c2749h3, i25, function1, interfaceC3048aMo12172C, i24);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(204883846);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: is1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35496m.m106003u();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            function12 = function1;
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            interfaceC3048aMo12172C.mo12271u(204888259);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: is1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35496m.m106006x(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i26 = i18 >> 18;
            final C21024h<Uri, Boolean> c21024hM106050j = c35504q.m106050j(function12, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i26 & 14) | 384);
            interfaceC3048aMo12172C.mo12271u(204892027);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(c21024hM106050j);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: is1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35496m.m106007y(c21024hM106050j, interfaceC53449i1, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            final C21024h<String, Boolean> c21024hM106047f = c35504q.m106047f(c2749h3, (Function1) objMo12199O3, interfaceC3048aMo12172C, i19 | 384);
            final C28655j.f fVar = (z15 && z16) ? C28655j.b.f106331a : z16 ? C28655j.e.f106334a : C28655j.c.f106332a;
            interfaceC3048aMo12172C.mo12271u(204908191);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(c21024hM106050j) | interfaceC3048aMo12172C.mo12203Q(c21024hM106047f) | interfaceC3048aMo12172C.mo12203Q(c21024hM106048h) | interfaceC3048aMo12172C.mo12203Q(list) | interfaceC3048aMo12172C.mo12203Q(c21024hM106049i) | interfaceC3048aMo12172C.mo12203Q(fVar);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O4 == companion.m12453a()) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                Function2 function2 = new Function2() { // from class: is1.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C35496m.m106008z(c21024hM106050j, c21024hM106047f, c21024hM106048h, list, c21024hM106049i, fVar, interfaceC53449i1, (EnumC35467b0) obj, (Context) obj2);
                    }
                };
                interfaceC3048a2.mo12187I(function2);
                objMo12199O4 = function2;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            C35516w.m106059d(z14, function0, (Function2) objMo12199O4, interfaceC3048a2, (i18 & 14) | (i26 & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function1<? super List<AttachmentUploadRequest>, Unit> function13 = function12;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35496m.m105974A(z14, i14, c2749h3, list, z15, z16, function13, function0, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final InterfaceC53449i1 m106003u() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: v */
    public static final Uri m106004v(InterfaceC53449i1<Uri> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: w */
    public static final void m106005w(InterfaceC53449i1<Uri> interfaceC53449i1, Uri uri) {
        interfaceC53449i1.setValue(uri);
    }

    /* renamed from: x */
    public static final Uri m106006x(InterfaceC53449i1 interfaceC53449i1) {
        return m106004v(interfaceC53449i1);
    }

    /* renamed from: y */
    public static final Unit m106007y(C21024h c21024h, InterfaceC53449i1 interfaceC53449i1, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        m106005w(interfaceC53449i1, m105979F(context, c21024h, null));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m106008z(C21024h c21024h, C21024h c21024h2, C21024h c21024h3, List list, C21024h c21024h4, C28655j.f fVar, InterfaceC53449i1 interfaceC53449i1, EnumC35467b0 selectedItem, Context context) {
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        Intrinsics.checkNotNullParameter(context, "context");
        int i14 = b.f135625a[selectedItem.ordinal()];
        if (i14 == 1) {
            m106005w(interfaceC53449i1, m105979F(context, c21024h, c21024h2));
        } else if (i14 == 2) {
            c21024h3.m77483a(list.toArray(new String[0]));
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            c21024h4.m77483a(C26148f.m77501a(fVar));
        }
        return Unit.f159932a;
    }
}
