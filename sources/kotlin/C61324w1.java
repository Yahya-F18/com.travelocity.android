package kotlin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import p222ey.DimensionsFragment;
import p222ey.UniversalProfileAvatarCropComponentFragment;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: CroppedImageValidationsUtil.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroid/net/Uri;", "uri", "Landroid/content/Context;", "context", "Lpw1/k;", "viewModel", "Ley/k0;", "cropSection", "", "d", "(Landroid/net/Uri;Landroid/content/Context;Lpw1/k;Ley/k0;)Z", "Lpw1/e1;", "e", "(Landroid/content/Context;Landroid/net/Uri;Ley/k0;)Lpw1/e1;", "imageUri", "Landroid/graphics/Bitmap;", "b", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/InputStream;", "inputStream", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/InputStream;)I", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.w1 */
/* loaded from: classes18.dex */
public final class C61324w1 {

    /* compiled from: CroppedImageValidationsUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lxv3/o0;)Landroid/graphics/Bitmap;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profileUpdate.CroppedImageValidationsUtilKt$getCorrectlyOrientedImage$2", m123675f = "CroppedImageValidationsUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw1.w1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Bitmap>, Object> {

        /* renamed from: d */
        public int f243873d;

        /* renamed from: e */
        public final /* synthetic */ Context f243874e;

        /* renamed from: f */
        public final /* synthetic */ Uri f243875f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Uri uri, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f243874e = context;
            this.f243875f = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f243874e, this.f243875f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            C23268a.m68194g();
            if (this.f243873d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                InputStream inputStreamOpenInputStream = this.f243874e.getContentResolver().openInputStream(this.f243875f);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                InputStream inputStreamOpenInputStream2 = this.f243874e.getContentResolver().openInputStream(this.f243875f);
                int iM191510c = C61324w1.m191510c(inputStreamOpenInputStream2);
                if (inputStreamOpenInputStream2 != null) {
                    inputStreamOpenInputStream2.close();
                }
                int i14 = iM191510c != 3 ? iM191510c != 6 ? iM191510c != 8 ? 0 : 270 : 90 : 180;
                if (i14 == 0) {
                    return bitmapDecodeStream;
                }
                Matrix matrix = new Matrix();
                matrix.preRotate(i14);
                return Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Bitmap> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final Object m191509b(@NotNull Context context, @NotNull Uri uri, @NotNull Continuation<? super Bitmap> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new a(context, uri, null), continuation);
    }

    /* renamed from: c */
    public static final int m191510c(InputStream inputStream) {
        if (inputStream != null) {
            try {
                try {
                    int attributeInt = new ExifInterface(inputStream).getAttributeInt("Orientation", 1);
                    CloseableKt.m123703a(inputStream, null);
                    return attributeInt;
                } finally {
                }
            } catch (Exception unused) {
            }
        }
        return 1;
    }

    /* renamed from: d */
    public static final boolean m191511d(@NotNull Uri uri, @NotNull Context context, @NotNull C61262k viewModel, @NotNull UniversalProfileAvatarCropComponentFragment cropSection) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(cropSection, "cropSection");
        AvatarValidationState avatarValidationStateM191512e = m191512e(context, uri, cropSection);
        if (!avatarValidationStateM191512e.getIsShowErrorBanner()) {
            return true;
        }
        viewModel.m191277V3(avatarValidationStateM191512e);
        return false;
    }

    @NotNull
    /* renamed from: e */
    public static final AvatarValidationState m191512e(@NotNull Context context, @NotNull Uri uri, @NotNull UniversalProfileAvatarCropComponentFragment cropSection) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cropSection, "cropSection");
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            UniversalProfileAvatarCropComponentFragment.MaxFileSizeValidation maxFileSizeValidation = cropSection.getMaxFileSizeValidation();
            UniversalProfileAvatarCropComponentFragment.MaxImageDimensionsValidation maxImageDimensionsValidation = cropSection.getMaxImageDimensionsValidation();
            DimensionsFragment dimensionsFragment = maxImageDimensionsValidation.getImageDimensions().getDimensionsFragment();
            return !C61310t2.m191424c(context, uri, maxFileSizeValidation.getSizeInMb()) ? C61310t2.m191422a(maxFileSizeValidation.getErrorSummary().getUniversalProfileErrorSummaryFragment()) : C61310t2.m191428g(inputStreamOpenInputStream, dimensionsFragment.getHeight(), dimensionsFragment.getWidth()) ? C61310t2.m191422a(maxImageDimensionsValidation.getErrorSummary().getUniversalProfileErrorSummaryFragment()) : new AvatarValidationState(null, false, null, null, 15, null);
        } catch (FileNotFoundException unused) {
            return new AvatarValidationState(null, false, null, null, 15, null);
        }
    }
}
