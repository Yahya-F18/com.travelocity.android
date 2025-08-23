package kk1;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.core.app.C3731a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k22.AbstractC38623b;
import k22.AttachmentData;
import k22.C38626e;
import k22.InterfaceC38625d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarActionItem;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p378kc.AffiliatesDownloadImagesGalleryForm;
import si2.C68779c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DownloadComponentViewModel.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u001b¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J%\u0010'\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\n2\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00102\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020<0;8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020<0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006H"}, m122960d2 = {"Lkk1/k;", "Landroidx/lifecycle/d1;", "Landroid/content/Context;", "context", "Lsi2/c;", "connectivityManager", "Lkc/cb;", "data", "<init>", "(Landroid/content/Context;Lsi2/c;Lkc/cb;)V", "", "id", "imageName", "imageUrl", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "r3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Lkk1/s0;", "state", "z3", "(Lkk1/s0;I)V", "A3", "()V", "Lkk1/d1;", "type", "Lkotlin/Function1;", "onGallery", "", "Lnd3/e;", "w3", "(Lkk1/d1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", Element.JSON_PROPERTY_KEY, "", "defaultValue", "t3", "(Landroid/content/Context;Ljava/lang/String;Z)Z", "status", "v3", "(Landroid/content/Context;Ljava/lang/String;Z)V", "q3", "d", "Landroid/content/Context;", "e", "Lkc/cb;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "u3", "()Ljava/lang/String;", "storagePermission", "Lk22/d;", "g", "Lk22/d;", "s3", "()Lk22/d;", "setFileManager", "(Lk22/d;)V", "fileManager", "Law3/e0;", "Lkk1/h;", "h", "Law3/e0;", "getStateFlow", "()Law3/e0;", "stateFlow", "Law3/s0;", "i", "Law3/s0;", "getUiState", "()Law3/s0;", "uiState", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kk1.k */
/* loaded from: classes18.dex */
public final class C40643k extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesDownloadImagesGalleryForm data;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String storagePermission;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC38625d fileManager;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<DownloadComponent> stateFlow;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<DownloadComponent> uiState;

    /* compiled from: DownloadComponentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kk1.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f158200a;

        static {
            int[] iArr = new int[EnumC40630d1.values().length];
            try {
                iArr[EnumC40630d1.f158159e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC40630d1.f158158d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f158200a = iArr;
        }
    }

    /* compiled from: DownloadComponentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.downloadImage.DownloadComponentViewModel$downloadImage$1", m123675f = "DownloadComponentViewModel.kt", m123676l = {69, TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: kk1.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f158201d;

        /* renamed from: f */
        public final /* synthetic */ int f158203f;

        /* renamed from: g */
        public final /* synthetic */ String f158204g;

        /* renamed from: h */
        public final /* synthetic */ AttachmentData f158205h;

        /* compiled from: DownloadComponentViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: kk1.k$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C40643k f158206d;

            /* renamed from: e */
            public final /* synthetic */ int f158207e;

            public a(C40643k c40643k, int i14) {
                this.f158206d = c40643k;
                this.f158207e = i14;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC38623b abstractC38623b, Continuation<? super Unit> continuation) {
                if (abstractC38623b instanceof AbstractC38623b.Completed) {
                    this.f158206d.m122118z3(EnumC40660s0.f158252e, this.f158207e);
                } else if ((abstractC38623b instanceof AbstractC38623b.d) || (abstractC38623b instanceof AbstractC38623b.e)) {
                    this.f158206d.m122118z3(EnumC40660s0.f158253f, this.f158207e);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, String str, AttachmentData attachmentData, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f158203f = i14;
            this.f158204g = str;
            this.f158205h = attachmentData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C40643k.this.new b(this.f158203f, this.f158204g, this.f158205h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f158201d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                kotlin.ResultKt.m122984b(r6)
                goto L60
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L3e
            L1e:
                kotlin.ResultKt.m122984b(r6)
                kk1.k r6 = kk1.C40643k.this
                kk1.s0 r1 = kk1.EnumC40660s0.f158251d
                int r4 = r5.f158203f
                r6.m122118z3(r1, r4)
                kk1.k r6 = kk1.C40643k.this
                k22.d r6 = r6.getFileManager()
                java.lang.String r1 = r5.f158204g
                k22.a r4 = r5.f158205h
                r5.f158201d = r3
                r3 = 0
                java.lang.Object r6 = r6.mo115499f(r1, r4, r3, r5)
                if (r6 != r0) goto L3e
                goto L5f
            L3e:
                kk1.k r6 = kk1.C40643k.this
                k22.d r6 = r6.getFileManager()
                java.lang.String r1 = r5.f158204g
                k22.c r6 = r6.mo115497d(r1)
                aw3.e0 r6 = r6.m115496a()
                kk1.k$b$a r1 = new kk1.k$b$a
                kk1.k r3 = kk1.C40643k.this
                int r4 = r5.f158203f
                r1.<init>(r3, r4)
                r5.f158201d = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kk1.C40643k.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C40643k(@NotNull Context context, @NotNull C68779c connectivityManager, @NotNull AffiliatesDownloadImagesGalleryForm data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
        this.data = data;
        this.storagePermission = "android.permission.WRITE_EXTERNAL_STORAGE";
        this.fileManager = new C38626e(context, "affiliates", connectivityManager);
        InterfaceC5597e0<DownloadComponent> interfaceC5597e0M25784a = C5629u0.m25784a(new DownloadComponent(null, false, null, 7, null));
        this.stateFlow = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        m122111q3();
        m122110A3();
    }

    /* renamed from: x3 */
    public static final Unit m122108x3(Function1 function1) {
        function1.invoke(EnumC40630d1.f158158d);
        return Unit.f159932a;
    }

    /* renamed from: y3 */
    public static final Unit m122109y3(Function1 function1) {
        function1.invoke(EnumC40630d1.f158159e);
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final void m122110A3() {
        DownloadComponent value;
        Activity activityM122121a = C40649n.m122121a(this.context);
        if (activityM122121a == null || C0149a.checkSelfPermission(activityM122121a, this.storagePermission) == 0 || Build.VERSION.SDK_INT >= 30 || C3731a.m16212j(activityM122121a, this.storagePermission) || !m122114t3(this.context, "has_Storage_Requested_Permission", false)) {
            return;
        }
        InterfaceC5597e0<DownloadComponent> interfaceC5597e0 = this.stateFlow;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, DownloadComponent.m122101b(value, null, true, null, 5, null)));
    }

    @NotNull
    public final InterfaceC5625s0<DownloadComponent> getUiState() {
        return this.uiState;
    }

    /* renamed from: q3 */
    public final void m122111q3() {
        DownloadComponent value;
        List<AffiliatesDownloadImagesGalleryForm.Image> listM117196c = this.data.m117196c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM117196c, 10));
        Iterator<T> it = listM117196c.iterator();
        while (it.hasNext()) {
            arrayList.add(new DownloadableImage((AffiliatesDownloadImagesGalleryForm.Image) it.next(), EnumC40660s0.f158254g));
        }
        InterfaceC5597e0<DownloadComponent> interfaceC5597e0 = this.stateFlow;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, DownloadComponent.m122101b(value, this.data, false, arrayList, 2, null)));
    }

    /* renamed from: r3 */
    public final void m122112r3(@NotNull String id4, @NotNull String imageName, @NotNull String imageUrl, int index) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(index, id4, new AttachmentData(imageName, "image/jpg", imageUrl, true, null, true, null, 80, null), null), 3, null);
    }

    @NotNull
    /* renamed from: s3, reason: from getter */
    public final InterfaceC38625d getFileManager() {
        return this.fileManager;
    }

    /* renamed from: t3 */
    public final boolean m122114t3(@NotNull Context context, @NotNull String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return context.getSharedPreferences("affiliates_shared_pref", 0).getBoolean(key, defaultValue);
    }

    @NotNull
    /* renamed from: u3, reason: from getter */
    public final String getStoragePermission() {
        return this.storagePermission;
    }

    /* renamed from: v3 */
    public final void m122116v3(@NotNull Context context, @NotNull String key, boolean status) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("affiliates_shared_pref", 0).edit();
        editorEdit.putBoolean(key, status);
        editorEdit.apply();
    }

    @NotNull
    /* renamed from: w3 */
    public final List<EGDSToolBarActionItem> m122117w3(@NotNull EnumC40630d1 type, @NotNull final Function1<? super EnumC40630d1, Unit> onGallery) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onGallery, "onGallery");
        EGDSToolBarActionItem eGDSToolBarActionItem = new EGDSToolBarActionItem(null, Integer.valueOf(C18515R.drawable.icon__view_list), null, null, null, false, new Function0() { // from class: kk1.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C40643k.m122108x3(onGallery);
            }
        }, 61, null);
        EGDSToolBarActionItem eGDSToolBarActionItem2 = new EGDSToolBarActionItem(null, Integer.valueOf(C18515R.drawable.icon__apps), null, null, null, false, new Function0() { // from class: kk1.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C40643k.m122109y3(onGallery);
            }
        }, 61, null);
        int i14 = a.f158200a[type.ordinal()];
        if (i14 == 1) {
            return C41062e.m123518e(eGDSToolBarActionItem);
        }
        if (i14 == 2) {
            return C41062e.m123518e(eGDSToolBarActionItem2);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: z3 */
    public final void m122118z3(@NotNull EnumC40660s0 state, int index) {
        DownloadComponent value;
        Intrinsics.checkNotNullParameter(state, "state");
        DownloadComponent value2 = this.stateFlow.getValue();
        if (index < 0 || index >= value2.m122104d().size()) {
            return;
        }
        List listT1 = CollectionsKt.m123358t1(value2.m122104d());
        listT1.set(index, DownloadableImage.m122200b(value2.m122104d().get(index), null, state, 1, null));
        InterfaceC5597e0<DownloadComponent> interfaceC5597e0 = this.stateFlow;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, DownloadComponent.m122101b(value, null, false, listT1, 3, null)));
    }
}
