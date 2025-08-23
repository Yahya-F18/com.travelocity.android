package kotlin;

import a03.C0083j;
import android.content.Context;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import cy.EditUniversalProfileMutation;
import cy.UniversalProfileQuery;
import io.ably.lib.transport.Defaults;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import kotlin.C88643b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileConfirmAvatarUploadRequestInput;
import md0.UniversalProfileContextInput;
import md0.UniversalProfileGenerateAvatarUploadUrlRequestInput;
import md0.ot4;
import md0.zs4;
import org.jetbrains.annotations.NotNull;
import p222ey.UIBannerFragment;
import p222ey.UniversalProfileAvatarCropComponentFragment;
import p222ey.UniversalProfileAvatarFormComponentFragment;
import p222ey.UniversalProfileAvatarUploadConfirmationComponentFragment;
import p222ey.UniversalProfileChangeAvatarFormFragment;
import p222ey.UniversalProfileErrorResponseFragment;
import p222ey.UniversalProfileErrorSummaryFragment;
import p222ey.UniversalProfileImageCropperFragment;
import p222ey.UniversalProfileImageUploadConfigurationFragment;
import p396l2.C42769r;
import p580rm.UniversalProfileGenerateS3UploadUrlMutation;
import rz2.C66892f0;
import tm.GenerateUploadUrlErrorResponseFragment;
import tm.UniversalProfileGenerateAvatarUploadUrlResponseFragment;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: AddOrChangeProfilePicViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u007f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u007f\u0010!\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u001fJW\u0010#\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b#\u0010$JG\u0010%\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0016¢\u0006\u0004\b)\u0010(J\u001e\u0010-\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0080@¢\u0006\u0004\b-\u0010.J\u001b\u00101\u001a\u00020\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020+0/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00162\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001b\u00108\u001a\u00020\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u0002070/¢\u0006\u0004\b8\u00102J\u0015\u0010;\u001a\u00020\u00162\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\u0018H\u0000¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\u00162\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00162\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00162\u0006\u0010H\u001a\u00020\u0018H\u0000¢\u0006\u0004\bI\u0010?J\u0017\u0010L\u001a\u00020\u00162\u0006\u0010K\u001a\u00020JH\u0000¢\u0006\u0004\bL\u0010MJ\u0097\u0001\u0010P\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020N2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00160\u00152\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u00152\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u00152\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\bP\u0010QJS\u0010S\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\t2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u00152\u0014\u0010R\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020\u00162\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bU\u0010MJ\u001d\u0010Z\u001a\u00020\u00162\u0006\u0010W\u001a\u00020V2\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\u0015\u0010^\u001a\u00020\u00162\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\u0015\u0010`\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b`\u0010aJV\u0010l\u001a\u00020\u00162\u0006\u0010c\u001a\u00020b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020\u00032'\u0010k\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020g0/¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(j\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\bl\u0010mR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020\u001a0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001a0t8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020@0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010rR\u001d\u0010~\u001a\b\u0012\u0004\u0012\u00020@0t8\u0006¢\u0006\f\n\u0004\b|\u0010v\u001a\u0004\b}\u0010xR\u0018\u0010\u0081\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010rR\u001f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00180t8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010v\u001a\u0005\b\u0085\u0001\u0010xR#\u0010\u0088\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010/0p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010rR'\u0010\u008b\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010/0t8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010v\u001a\u0005\b\u008a\u0001\u0010xR#\u0010\u008e\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008c\u00010/0p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010rR'\u0010\u0091\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008c\u00010/0t8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010v\u001a\u0005\b\u0090\u0001\u0010xR\u001c\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020D0p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010rR \u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020D0t8\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010v\u001a\u0005\b\u0095\u0001\u0010xR*\u0010\u009e\u0001\u001a\u00030\u0097\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00180p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010rR\u001f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00180t8\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010v\u001a\u0005\b¢\u0001\u0010xR\u001c\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020J0p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b£\u0001\u0010rR(\u0010ª\u0001\u001a\u00020\\8\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0005\b©\u0001\u0010_R\u001a\u0010®\u0001\u001a\u00030«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R,\u0010K\u001a\b\u0012\u0004\u0012\u00020J0t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¯\u0001\u0010v\u001a\u0005\b°\u0001\u0010x\"\u0006\b±\u0001\u0010²\u0001R\u001f\u0010µ\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010³\u00010p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b´\u0001\u0010rR#\u0010¸\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010³\u00010t8\u0006¢\u0006\u000e\n\u0005\b¶\u0001\u0010v\u001a\u0005\b·\u0001\u0010x¨\u0006¹\u0001"}, m122960d2 = {"Lpw1/k;", "Landroidx/lifecycle/d1;", "Lkotlin/Function0;", "La03/j;", "sharedUIMutationsViewModel", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/net/Uri;", "croppedUri", "", "category", "uploadUrl", "md5Hash", "Lpw1/i2;", "z3", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpw1/i2;", "Landroid/content/Context;", "context", "viewModel", "Ley/k0;", "cropSection", "Lkotlin/Function1;", "", "onSave", "Lpw1/e1;", "validationError", "", "updateButtonState", "uploadAvatarInitiated", "defaultImageConfiguration", "L3", "(Landroid/content/Context;Lpw1/k;Ley/k0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lpw1/i2;)V", "s3uploadImageConfig", "N3", "imageConfiguration", "e4", "(Lpw1/i2;Ley/k0;Landroid/content/Context;Lpw1/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "U3", "(Lpw1/i2;Lpw1/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Z3", "()V", "R3", "Lma/y0;", "Lcy/d$b;", "travelerInformationFormQuery", "y3", "(Lma/y0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/d;", "it", "K3", "(Luz2/d;)V", "Lcy/a;", "editUniversalProfileMutation", "u3", "(Lcy/a;)V", "Lcy/a$c;", "M3", "Lcy/a$b;", ReqResponseLog.KEY_RESPONSE, "Q3", "(Lcy/a$b;)V", "avatarValidationState", "b4", "(Lpw1/e1;)V", "Lpw1/y2;", "status", "d4", "(Lpw1/y2;)V", "Lpw1/y3;", "requestType", "Y3", "(Lpw1/y3;)V", "croppedImageValidationState", "V3", "Lpw1/v2;", "inputParams", "X3", "(Lpw1/v2;)V", "Ley/y3;", "isAvatarS3UploadExperimentEnabled", "O3", "(Ley/y3;Landroid/content/Context;Lpw1/k;Ley/k0;Lkotlin/jvm/functions/Function1;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Boolean;)V", "onComplete", "w3", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "S3", "Ley/r1;", "profileUploadData", "Ltz2/v;", "localTracking", "a4", "(Ley/r1;Ltz2/v;)V", "Lpw1/v1;", "croppedImageData", "c4", "(Lpw1/v1;)V", "E3", "(Landroid/content/Context;)Landroid/net/Uri;", "Lmd0/u40;", "contextInput", "Lmd0/qu4;", "universalProfileContextInput", "sharedUiViewModel", "Lrm/g$b;", "Lkotlin/ParameterName;", "name", "result", "onResult", "A3", "(Lmd0/u40;Ljava/lang/String;Lmd0/qu4;La03/j;Lkotlin/jvm/functions/Function1;)V", "d", "Lkotlin/jvm/functions/Function0;", "Law3/e0;", "e", "Law3/e0;", "_isBottomSheetVisible", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "T3", "()Law3/s0;", "isBottomSheetVisible", "g", "_profileUploadStatus", "h", "I3", "profileUploadStatus", "i", "Z", "isProfileZoomedIn", "j", "_avatarValidationState", "k", "C3", "Lpw1/z2;", "l", "_travelerProfileAvatarFormState", "m", "J3", "travelerProfileAvatarFormState", "Lpw1/d1;", "n", "_editUniversalProfileState", "o", "F3", "editUniversalProfileState", "p", "_requestType", "q", "getRequestTypeState", "requestTypeState", "Lpw1/u2;", "r", "Lpw1/u2;", "getValidationScreen", "()Lpw1/u2;", "setValidationScreen", "(Lpw1/u2;)V", "validationScreen", "s", "_croppedImageValidationState", "t", "D3", "u", "_inputParams", Defaults.ABLY_VERSION_PARAM, "Lpw1/v1;", "H3", "()Lpw1/v1;", "W3", "imageData", "", "w", "F", "scale", "x", "getInputParams", "setInputParams", "(Law3/s0;)V", "Ltm/f8$b;", "y", "_generateUploadUrlErrorResponse", "z", "G3", "generateUploadUrlErrorResponse", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.k */
/* loaded from: classes18.dex */
public final class C61262k extends AbstractC4086d1 {

    /* renamed from: A */
    public static final int f243598A = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<C0083j> sharedUIMutationsViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isBottomSheetVisible;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isBottomSheetVisible;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EnumC61335y2> _profileUploadStatus;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<EnumC61335y2> profileUploadStatus;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isProfileZoomedIn;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AvatarValidationState> _avatarValidationState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AvatarValidationState> avatarValidationState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<TravelerProfileAvatarFormData>> _travelerProfileAvatarFormState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<TravelerProfileAvatarFormData>> travelerProfileAvatarFormState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<AvatarUploadData>> _editUniversalProfileState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AvatarUploadData>> editUniversalProfileState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EnumC61336y3> _requestType;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<EnumC61336y3> requestTypeState;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public EnumC61315u2 validationScreen;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AvatarValidationState> _croppedImageValidationState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AvatarValidationState> croppedImageValidationState;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InputParams> _inputParams;

    /* renamed from: v, reason: from kotlin metadata */
    public CroppedImageData imageData;

    /* renamed from: w, reason: from kotlin metadata */
    public float scale;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<InputParams> inputParams;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<UniversalProfileGenerateAvatarUploadUrlResponseFragment.UploadFailureError> _generateUploadUrlErrorResponse;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<UniversalProfileGenerateAvatarUploadUrlResponseFragment.UploadFailureError> generateUploadUrlErrorResponse;

    /* compiled from: AddOrChangeProfilePicViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeProfilePicViewModel", m123675f = "AddOrChangeProfilePicViewModel.kt", m123676l = {93}, m123677m = "callTravelerInformationForm$customer_profile_productionRelease")
    /* renamed from: pw1.k$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f243622d;

        /* renamed from: f */
        public int f243624f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f243622d = obj;
            this.f243624f |= Integer.MIN_VALUE;
            return C61262k.this.m191289y3(null, this);
        }
    }

    /* compiled from: AddOrChangeProfilePicViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw1.k$b */
    public static final class b<T> implements InterfaceC5606j {
        public b() {
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<UniversalProfileQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            C61262k.this.m191267K3(abstractC76863d);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C61262k() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: B3 */
    public static final Unit m191248B3(C61262k c61262k, Function1 function1, AbstractC76863d result) {
        UniversalProfileGenerateS3UploadUrlMutation.EditUniversalProfile cVarM205985a;
        UniversalProfileGenerateS3UploadUrlMutation.GenerateAvatarUploadUrl dVarM205986a;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            if (((UniversalProfileGenerateS3UploadUrlMutation.Data) success.mo240752a()).getEditUniversalProfile().getGenerateAvatarUploadUrl().getUniversalProfileGenerateAvatarUploadUrlResponseFragment() != null) {
                UniversalProfileGenerateAvatarUploadUrlResponseFragment universalProfileGenerateAvatarUploadUrlResponseFragmentM205988b = ((UniversalProfileGenerateS3UploadUrlMutation.Data) success.mo240752a()).getEditUniversalProfile().getGenerateAvatarUploadUrl().getUniversalProfileGenerateAvatarUploadUrlResponseFragment();
                c61262k._generateUploadUrlErrorResponse.setValue(universalProfileGenerateAvatarUploadUrlResponseFragmentM205988b != null ? universalProfileGenerateAvatarUploadUrlResponseFragmentM205988b.getUploadFailureError() : null);
                function1.invoke(result);
            } else if (((UniversalProfileGenerateS3UploadUrlMutation.Data) success.mo240752a()).getEditUniversalProfile().getGenerateAvatarUploadUrl().getGenerateUploadUrlErrorResponseFragment() != null) {
                function1.invoke(result);
            }
        } else if (result instanceof AbstractC76863d.Error) {
            UniversalProfileGenerateS3UploadUrlMutation.Data bVar = (UniversalProfileGenerateS3UploadUrlMutation.Data) ((AbstractC76863d.Error) result).mo240752a();
            if (bVar != null && (cVarM205985a = bVar.getEditUniversalProfile()) != null && (dVarM205986a = cVarM205985a.getGenerateAvatarUploadUrl()) != null && dVarM205986a.getGenerateUploadUrlErrorResponseFragment() != null) {
                function1.invoke(result);
            }
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: P3 */
    public static final Unit m191249P3(UniversalProfileImageUploadConfigurationFragment universalProfileImageUploadConfigurationFragment, C61262k c61262k, Uri uri, String str, UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment, Context context, C61262k c61262k2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, String str2) {
        ImageConfiguration imageConfigurationM191290z3 = c61262k.m191290z3(uri, universalProfileImageUploadConfigurationFragment.getCategory().getRawValue(), str2 == null ? "" : str2, str);
        if (str2 == null) {
            c61262k.m191286e4(imageConfigurationM191290z3, universalProfileAvatarCropComponentFragment, context, c61262k2, function1, function12);
        } else {
            c61262k.m191270N3(context, c61262k2, universalProfileAvatarCropComponentFragment, function13, function1, function12, function14, imageConfigurationM191290z3);
        }
        return Unit.f159932a;
    }

    /* renamed from: t3 */
    public static final C0083j m191255t3() {
        return C66892f0.m209686k();
    }

    /* renamed from: v3 */
    public static final Unit m191256v3(C61262k c61262k, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c61262k.m191269M3(it);
        return Unit.f159932a;
    }

    /* renamed from: x3 */
    public static final Unit m191257x3(Function1 function1, Function1 function12, Function1 function13, AbstractC76863d response) {
        UniversalProfileGenerateS3UploadUrlMutation.EditUniversalProfile cVarM205985a;
        UniversalProfileGenerateS3UploadUrlMutation.GenerateAvatarUploadUrl dVarM205986a;
        GenerateUploadUrlErrorResponseFragment generateUploadUrlErrorResponseFragmentM205987a;
        UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment;
        UniversalProfileErrorSummaryFragment.Summary summary;
        UIBannerFragment uIBannerFragment;
        UniversalProfileGenerateS3UploadUrlMutation.EditUniversalProfile cVarM205985a2;
        UniversalProfileGenerateS3UploadUrlMutation.GenerateAvatarUploadUrl dVarM205986a2;
        UniversalProfileGenerateAvatarUploadUrlResponseFragment universalProfileGenerateAvatarUploadUrlResponseFragmentM205988b;
        Intrinsics.checkNotNullParameter(response, "response");
        UniversalProfileGenerateS3UploadUrlMutation.Data bVar = (UniversalProfileGenerateS3UploadUrlMutation.Data) response.mo240752a();
        if (bVar != null && (cVarM205985a2 = bVar.getEditUniversalProfile()) != null && (dVarM205986a2 = cVarM205985a2.getGenerateAvatarUploadUrl()) != null && (universalProfileGenerateAvatarUploadUrlResponseFragmentM205988b = dVarM205986a2.getUniversalProfileGenerateAvatarUploadUrlResponseFragment()) != null) {
            function1.invoke(universalProfileGenerateAvatarUploadUrlResponseFragmentM205988b.getUrl());
        }
        UniversalProfileGenerateS3UploadUrlMutation.Data bVar2 = (UniversalProfileGenerateS3UploadUrlMutation.Data) response.mo240752a();
        if (bVar2 == null || (cVarM205985a = bVar2.getEditUniversalProfile()) == null || (dVarM205986a = cVarM205985a.getGenerateAvatarUploadUrl()) == null || (generateUploadUrlErrorResponseFragmentM205987a = dVarM205986a.getGenerateUploadUrlErrorResponseFragment()) == null) {
            return Unit.f159932a;
        }
        GenerateUploadUrlErrorResponseFragment.ErrorSummary errorSummary = generateUploadUrlErrorResponseFragmentM205987a.getErrorSummary();
        String message = (errorSummary == null || (universalProfileErrorSummaryFragment = errorSummary.getUniversalProfileErrorSummaryFragment()) == null || (summary = universalProfileErrorSummaryFragment.getSummary()) == null || (uIBannerFragment = summary.getUIBannerFragment()) == null) ? null : uIBannerFragment.getMessage();
        if (message == null) {
            message = "";
        }
        function12.invoke(new AvatarValidationState(message, true, null, null, 12, null));
        function13.invoke(Boolean.TRUE);
        function1.invoke(null);
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final void m191258A3(@NotNull ContextInput contextInput, @NotNull String md5Hash, @NotNull UniversalProfileContextInput universalProfileContextInput, @NotNull C0083j sharedUiViewModel, @NotNull final Function1<? super AbstractC76863d<UniversalProfileGenerateS3UploadUrlMutation.Data>, Unit> onResult) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(md5Hash, "md5Hash");
        Intrinsics.checkNotNullParameter(universalProfileContextInput, "universalProfileContextInput");
        Intrinsics.checkNotNullParameter(sharedUiViewModel, "sharedUiViewModel");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        C0083j.m233s3(sharedUiViewModel, new UniversalProfileGenerateS3UploadUrlMutation(contextInput, new UniversalProfileClientInfoInput(null, ot4.f197256g, 1, null), universalProfileContextInput, new UniversalProfileGenerateAvatarUploadUrlRequestInput(md5Hash)), null, new Function1() { // from class: pw1.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61262k.m191248B3(this.f243562d, onResult, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: C3 */
    public final InterfaceC5625s0<AvatarValidationState> m191259C3() {
        return this.avatarValidationState;
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC5625s0<AvatarValidationState> m191260D3() {
        return this.croppedImageValidationState;
    }

    @NotNull
    /* renamed from: E3 */
    public final Uri m191261E3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CroppedImageData croppedImageDataM191264H3 = m191264H3();
        return C61300r2.m191355L(context, C61300r2.m191354K(C61300r2.m191352I(croppedImageDataM191264H3.getBitmap(), C42769r.m134846g(croppedImageDataM191264H3.getLayoutCoordinates().mo14052b()) * croppedImageDataM191264H3.getScale(), C42769r.m134845f(croppedImageDataM191264H3.getLayoutCoordinates().mo14052b()) * croppedImageDataM191264H3.getScale()), C61300r2.m191351H(croppedImageDataM191264H3.getLayoutCoordinates())));
    }

    @NotNull
    /* renamed from: F3 */
    public final InterfaceC5625s0<AbstractC76863d<AvatarUploadData>> m191262F3() {
        return this.editUniversalProfileState;
    }

    @NotNull
    /* renamed from: G3 */
    public final InterfaceC5625s0<UniversalProfileGenerateAvatarUploadUrlResponseFragment.UploadFailureError> m191263G3() {
        return this.generateUploadUrlErrorResponse;
    }

    @NotNull
    /* renamed from: H3 */
    public final CroppedImageData m191264H3() {
        CroppedImageData croppedImageData = this.imageData;
        if (croppedImageData != null) {
            return croppedImageData;
        }
        Intrinsics.m123828w("imageData");
        return null;
    }

    @NotNull
    /* renamed from: I3 */
    public final InterfaceC5625s0<EnumC61335y2> m191265I3() {
        return this.profileUploadStatus;
    }

    @NotNull
    /* renamed from: J3 */
    public final InterfaceC5625s0<AbstractC76863d<TravelerProfileAvatarFormData>> m191266J3() {
        return this.travelerProfileAvatarFormState;
    }

    /* renamed from: K3 */
    public final void m191267K3(@NotNull AbstractC76863d<UniversalProfileQuery.Data> it) {
        UniversalProfileAvatarFormComponentFragment.ChangeAvatarForm changeAvatarForm;
        Intrinsics.checkNotNullParameter(it, "it");
        UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment = null;
        if (it instanceof AbstractC76863d.Loading) {
            this._travelerProfileAvatarFormState.setValue(new AbstractC76863d.Loading(null, null, 2, null));
            return;
        }
        if (!(it instanceof AbstractC76863d.Success)) {
            if (!(it instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            this._travelerProfileAvatarFormState.setValue(new AbstractC76863d.Error(null, ((AbstractC76863d.Error) it).getThrowable(), null, null, 12, null));
        } else {
            UniversalProfileAvatarFormComponentFragment universalProfileAvatarFormComponentFragmentM61351a = ((UniversalProfileQuery.Data) ((AbstractC76863d.Success) it).mo240752a()).getUniversalProfile().getTravelerAvatarForm().getUniversalProfileAvatarFormComponentFragment();
            if (universalProfileAvatarFormComponentFragmentM61351a != null && (changeAvatarForm = universalProfileAvatarFormComponentFragmentM61351a.getChangeAvatarForm()) != null) {
                universalProfileChangeAvatarFormFragment = changeAvatarForm.getUniversalProfileChangeAvatarFormFragment();
            }
            this._travelerProfileAvatarFormState.setValue(universalProfileChangeAvatarFormFragment != null ? new AbstractC76863d.Success<>(new TravelerProfileAvatarFormData(universalProfileChangeAvatarFormFragment), false, null, null, 14, null) : new AbstractC76863d.Error(null, new Throwable("Error fetching traveler information form"), null, null, 12, null));
        }
    }

    /* renamed from: L3 */
    public final void m191268L3(Context context, C61262k viewModel, UniversalProfileAvatarCropComponentFragment cropSection, Function1<? super ImageConfiguration, Unit> onSave, Function1<? super AvatarValidationState, Unit> validationError, Function1<? super Boolean, Unit> updateButtonState, Function1<? super Boolean, Unit> uploadAvatarInitiated, ImageConfiguration defaultImageConfiguration) {
        if (m191286e4(defaultImageConfiguration, cropSection, context, viewModel, validationError, updateButtonState)) {
            m191276U3(defaultImageConfiguration, viewModel, onSave, uploadAvatarInitiated);
        }
    }

    /* renamed from: M3 */
    public final void m191269M3(@NotNull AbstractC76863d<EditUniversalProfileMutation.Data> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Loading) {
            this._editUniversalProfileState.setValue(new AbstractC76863d.Loading(null, null, 2, null));
        } else if (it instanceof AbstractC76863d.Success) {
            m191272Q3(((EditUniversalProfileMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getEditUniversalProfile().getConfirmAvatarUpload());
        } else {
            if (!(it instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            m191277V3(new AvatarValidationState("Sorry, something went wrong on our end. Please try again.", true, null, null, 12, null));
        }
    }

    /* renamed from: N3 */
    public final void m191270N3(Context context, C61262k viewModel, UniversalProfileAvatarCropComponentFragment cropSection, Function1<? super ImageConfiguration, Unit> onSave, Function1<? super AvatarValidationState, Unit> validationError, Function1<? super Boolean, Unit> updateButtonState, Function1<? super Boolean, Unit> uploadAvatarInitiated, ImageConfiguration s3uploadImageConfig) {
        if (m191286e4(s3uploadImageConfig, cropSection, context, viewModel, validationError, updateButtonState)) {
            m191276U3(s3uploadImageConfig, viewModel, onSave, uploadAvatarInitiated);
        }
    }

    /* renamed from: O3 */
    public final void m191271O3(@NotNull final UniversalProfileImageUploadConfigurationFragment imageConfiguration, @NotNull final Context context, @NotNull final C61262k viewModel, @NotNull final UniversalProfileAvatarCropComponentFragment cropSection, @NotNull final Function1<? super ImageConfiguration, Unit> onSave, @NotNull final Uri croppedUri, @NotNull final Function1<? super AvatarValidationState, Unit> validationError, @NotNull final Function1<? super Boolean, Unit> uploadAvatarInitiated, @NotNull final Function1<? super Boolean, Unit> updateButtonState, Boolean isAvatarS3UploadExperimentEnabled) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(imageConfiguration, "imageConfiguration");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(cropSection, "cropSection");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Intrinsics.checkNotNullParameter(croppedUri, "croppedUri");
        Intrinsics.checkNotNullParameter(validationError, "validationError");
        Intrinsics.checkNotNullParameter(uploadAvatarInitiated, "uploadAvatarInitiated");
        Intrinsics.checkNotNullParameter(updateButtonState, "updateButtonState");
        if (Intrinsics.m123810e(isAvatarS3UploadExperimentEnabled, Boolean.TRUE)) {
            final String strM191215a = C61232e.m191215a(new File(String.valueOf(croppedUri.getPath())));
            m191288w3(strM191215a, validationError, updateButtonState, new Function1() { // from class: pw1.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61262k.m191249P3(imageConfiguration, this, croppedUri, strM191215a, cropSection, context, viewModel, validationError, updateButtonState, onSave, uploadAvatarInitiated, (String) obj);
                }
            });
        } else {
            m191268L3(context, viewModel, cropSection, onSave, validationError, updateButtonState, uploadAvatarInitiated, m191290z3(croppedUri, imageConfiguration.getCategory().getRawValue(), imageConfiguration.getUploadUrl(), null));
        }
    }

    /* renamed from: Q3 */
    public final void m191272Q3(@NotNull EditUniversalProfileMutation.ConfirmAvatarUpload response) {
        UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment;
        UniversalProfileErrorSummaryFragment.Summary summary;
        UIBannerFragment uIBannerFragment;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getUniversalProfileErrorResponseFragment() == null) {
            if (response.getUniversalProfileAvatarUploadConfirmationComponentFragment() != null) {
                UniversalProfileAvatarUploadConfirmationComponentFragment universalProfileAvatarUploadConfirmationComponentFragmentM61324a = response.getUniversalProfileAvatarUploadConfirmationComponentFragment();
                this._editUniversalProfileState.setValue(new AbstractC76863d.Success(new AvatarUploadData(universalProfileAvatarUploadConfirmationComponentFragmentM61324a.getConfirmButton().getUniversalProfileButtonFragment(), universalProfileAvatarUploadConfirmationComponentFragmentM61324a.getNavigationBar().getUniversalProfileNavigationBarFragment(), universalProfileAvatarUploadConfirmationComponentFragmentM61324a.getHeading().getUniversalProfileHeadingFragment(), true, universalProfileAvatarUploadConfirmationComponentFragmentM61324a.m77029a()), false, null, null, 14, null));
                return;
            }
            return;
        }
        UniversalProfileErrorResponseFragment.ErrorSummary errorSummary = response.getUniversalProfileErrorResponseFragment().getErrorSummary();
        String message = (errorSummary == null || (universalProfileErrorSummaryFragment = errorSummary.getUniversalProfileErrorSummaryFragment()) == null || (summary = universalProfileErrorSummaryFragment.getSummary()) == null || (uIBannerFragment = summary.getUIBannerFragment()) == null) ? null : uIBannerFragment.getMessage();
        InterfaceC5597e0<AvatarValidationState> interfaceC5597e0 = this._avatarValidationState;
        if (message == null) {
            message = "";
        }
        interfaceC5597e0.setValue(new AvatarValidationState(message, true, null, null, 12, null));
    }

    /* renamed from: R3 */
    public final void m191273R3() {
        this._isBottomSheetVisible.setValue(Boolean.FALSE);
    }

    /* renamed from: S3 */
    public final void m191274S3(@NotNull InputParams inputParams) {
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        UniversalProfileConfirmAvatarUploadRequestInput universalProfileConfirmAvatarUploadRequestInput = new UniversalProfileConfirmAvatarUploadRequestInput(this.requestTypeState.getValue() == EnumC61336y3.f243914d ? zs4.f207849g : zs4.f207850h);
        if (inputParams.getContextInput() == null || inputParams.getUniversalProfileContext() == null) {
            return;
        }
        m191287u3(new EditUniversalProfileMutation(inputParams.getContextInput(), inputParams.getUniversalProfileContext(), universalProfileConfirmAvatarUploadRequestInput));
    }

    @NotNull
    /* renamed from: T3 */
    public final InterfaceC5625s0<Boolean> m191275T3() {
        return this.isBottomSheetVisible;
    }

    /* renamed from: U3 */
    public final void m191276U3(ImageConfiguration imageConfiguration, C61262k viewModel, Function1<? super ImageConfiguration, Unit> onSave, Function1<? super Boolean, Unit> uploadAvatarInitiated) {
        uploadAvatarInitiated.invoke(Boolean.TRUE);
        onSave.invoke(new ImageConfiguration(imageConfiguration.getUri(), imageConfiguration.getCategory(), imageConfiguration.getUploadUrl(), imageConfiguration.getMd5Hash()));
        viewModel.m191285d4(EnumC61335y2.f243909d);
    }

    /* renamed from: V3 */
    public final void m191277V3(@NotNull AvatarValidationState croppedImageValidationState) {
        AvatarValidationState value;
        Intrinsics.checkNotNullParameter(croppedImageValidationState, "croppedImageValidationState");
        InterfaceC5597e0<AvatarValidationState> interfaceC5597e0 = this._croppedImageValidationState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, AvatarValidationState.m191216b(value, croppedImageValidationState.getErrorMessage(), croppedImageValidationState.getIsShowErrorBanner(), croppedImageValidationState.getErrorIconToken(), null, 8, null)));
    }

    /* renamed from: W3 */
    public final void m191278W3(@NotNull CroppedImageData croppedImageData) {
        Intrinsics.checkNotNullParameter(croppedImageData, "<set-?>");
        this.imageData = croppedImageData;
    }

    /* renamed from: X3 */
    public final void m191279X3(@NotNull InputParams inputParams) {
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        this._inputParams.setValue(inputParams);
    }

    /* renamed from: Y3 */
    public final void m191280Y3(@NotNull EnumC61336y3 requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this._requestType.setValue(requestType);
    }

    /* renamed from: Z3 */
    public final void m191281Z3() {
        this._isBottomSheetVisible.setValue(Boolean.TRUE);
    }

    /* renamed from: a4 */
    public final void m191282a4(@NotNull UniversalProfileChangeAvatarFormFragment profileUploadData, @NotNull InterfaceC74590v localTracking) {
        Intrinsics.checkNotNullParameter(profileUploadData, "profileUploadData");
        Intrinsics.checkNotNullParameter(localTracking, "localTracking");
        if (this.isProfileZoomedIn) {
            Iterator<T> it = profileUploadData.getCropSection().getUniversalProfileAvatarCropComponentFragment().getImageCropper().getUniversalProfileImageCropperFragment().m77341a().iterator();
            while (it.hasNext()) {
                C88643b.m278529e(((UniversalProfileImageCropperFragment.ZoomAnalytic) it.next()).getUniversalProfileInteractionAnalyticEvent(), localTracking);
            }
        }
    }

    /* renamed from: b4 */
    public final void m191283b4(@NotNull AvatarValidationState avatarValidationState) {
        AvatarValidationState value;
        Intrinsics.checkNotNullParameter(avatarValidationState, "avatarValidationState");
        InterfaceC5597e0<AvatarValidationState> interfaceC5597e0 = this._avatarValidationState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, AvatarValidationState.m191216b(value, avatarValidationState.getErrorMessage(), avatarValidationState.getIsShowErrorBanner(), avatarValidationState.getErrorIconToken(), null, 8, null)));
    }

    /* renamed from: c4 */
    public final void m191284c4(@NotNull CroppedImageData croppedImageData) {
        Intrinsics.checkNotNullParameter(croppedImageData, "croppedImageData");
        m191278W3(croppedImageData);
        if (m191264H3().getScale() == 1.0f) {
            return;
        }
        this.isProfileZoomedIn = true;
    }

    /* renamed from: d4 */
    public final void m191285d4(@NotNull EnumC61335y2 status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == EnumC61335y2.f243910e) {
            m191274S3(this.inputParams.getValue());
        } else {
            this._profileUploadStatus.setValue(status);
        }
    }

    /* renamed from: e4 */
    public final boolean m191286e4(ImageConfiguration imageConfiguration, UniversalProfileAvatarCropComponentFragment cropSection, Context context, C61262k viewModel, Function1<? super AvatarValidationState, Unit> validationError, Function1<? super Boolean, Unit> updateButtonState) {
        AvatarValidationState avatarValidationStateM191406v = C61308t0.m191406v(imageConfiguration, context);
        if (avatarValidationStateM191406v.getIsShowErrorBanner()) {
            validationError.invoke(avatarValidationStateM191406v);
            return false;
        }
        if (C61324w1.m191511d(imageConfiguration.getUri(), context, viewModel, cropSection)) {
            return true;
        }
        updateButtonState.invoke(Boolean.TRUE);
        return false;
    }

    /* renamed from: u3 */
    public final void m191287u3(@NotNull EditUniversalProfileMutation editUniversalProfileMutation) {
        Intrinsics.checkNotNullParameter(editUniversalProfileMutation, "editUniversalProfileMutation");
        C0083j.m233s3(C66892f0.m209686k(), editUniversalProfileMutation, null, new Function1() { // from class: pw1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61262k.m191256v3(this.f243529d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: w3 */
    public final void m191288w3(@NotNull String md5Hash, @NotNull final Function1<? super AvatarValidationState, Unit> validationError, @NotNull final Function1<? super Boolean, Unit> updateButtonState, @NotNull final Function1<? super String, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(md5Hash, "md5Hash");
        Intrinsics.checkNotNullParameter(validationError, "validationError");
        Intrinsics.checkNotNullParameter(updateButtonState, "updateButtonState");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        C0083j c0083jInvoke = this.sharedUIMutationsViewModel.invoke();
        UniversalProfileContextInput universalProfileContext = this.inputParams.getValue().getUniversalProfileContext();
        if (universalProfileContext == null) {
            onComplete.invoke(null);
            return;
        }
        ContextInput contextInput = this.inputParams.getValue().getContextInput();
        if (contextInput != null) {
            m191258A3(contextInput, md5Hash, universalProfileContext, c0083jInvoke, new Function1() { // from class: pw1.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61262k.m191257x3(onComplete, validationError, updateButtonState, (AbstractC76863d) obj);
                }
            });
        } else {
            onComplete.invoke(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: y3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m191289y3(@org.jetbrains.annotations.NotNull ma.InterfaceC46510y0<cy.UniversalProfileQuery.Data> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof kotlin.C61262k.a
            if (r0 == 0) goto L13
            r0 = r14
            pw1.k$a r0 = (kotlin.C61262k.a) r0
            int r1 = r0.f243624f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f243624f = r1
            goto L18
        L13:
            pw1.k$a r0 = new pw1.k$a
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f243622d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f243624f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L2d:
            kotlin.ResultKt.m122984b(r14)
            goto L57
        L31:
            kotlin.ResultKt.m122984b(r14)
            r14 = 7
            r2 = 0
            r4 = 0
            a03.n r5 = rz2.C66892f0.m209688m(r2, r4, r4, r14, r2)
            r10 = 14
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r6 = r13
            a03.InterfaceC0087n.a.m243a(r5, r6, r7, r8, r9, r10, r11)
            aw3.s0 r13 = r5.getState()
            pw1.k$b r14 = new pw1.k$b
            r14.<init>()
            r0.f243624f = r3
            java.lang.Object r12 = r13.collect(r14, r0)
            if (r12 != r1) goto L57
            return r1
        L57:
            kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C61262k.m191289y3(ma.y0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: z3 */
    public final ImageConfiguration m191290z3(Uri croppedUri, String category, String uploadUrl, String md5Hash) {
        if (uploadUrl == null) {
            uploadUrl = "";
        }
        return new ImageConfiguration(croppedUri, category, uploadUrl, md5Hash);
    }

    public /* synthetic */ C61262k(Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function0() { // from class: pw1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C61262k.m191255t3();
            }
        } : function0);
    }

    public C61262k(@NotNull Function0<C0083j> sharedUIMutationsViewModel) {
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._isBottomSheetVisible = interfaceC5597e0M25784a;
        this.isBottomSheetVisible = interfaceC5597e0M25784a;
        InterfaceC5597e0<EnumC61335y2> interfaceC5597e0M25784a2 = C5629u0.m25784a(EnumC61335y2.f243909d);
        this._profileUploadStatus = interfaceC5597e0M25784a2;
        this.profileUploadStatus = interfaceC5597e0M25784a2;
        InterfaceC5597e0<AvatarValidationState> interfaceC5597e0M25784a3 = C5629u0.m25784a(new AvatarValidationState(null, false, null, null, 15, null));
        this._avatarValidationState = interfaceC5597e0M25784a3;
        this.avatarValidationState = interfaceC5597e0M25784a3;
        InterfaceC5597e0<AbstractC76863d<TravelerProfileAvatarFormData>> interfaceC5597e0M25784a4 = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._travelerProfileAvatarFormState = interfaceC5597e0M25784a4;
        this.travelerProfileAvatarFormState = interfaceC5597e0M25784a4;
        InterfaceC5597e0<AbstractC76863d<AvatarUploadData>> interfaceC5597e0M25784a5 = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._editUniversalProfileState = interfaceC5597e0M25784a5;
        this.editUniversalProfileState = interfaceC5597e0M25784a5;
        InterfaceC5597e0<EnumC61336y3> interfaceC5597e0M25784a6 = C5629u0.m25784a(EnumC61336y3.f243914d);
        this._requestType = interfaceC5597e0M25784a6;
        this.requestTypeState = interfaceC5597e0M25784a6;
        this.validationScreen = EnumC61315u2.f243844d;
        InterfaceC5597e0<AvatarValidationState> interfaceC5597e0M25784a7 = C5629u0.m25784a(new AvatarValidationState(null, false, null, null, 15, null));
        this._croppedImageValidationState = interfaceC5597e0M25784a7;
        this.croppedImageValidationState = interfaceC5597e0M25784a7;
        InterfaceC5597e0<InputParams> interfaceC5597e0M25784a8 = C5629u0.m25784a(new InputParams(null, null));
        this._inputParams = interfaceC5597e0M25784a8;
        this.scale = 1.0f;
        this.inputParams = interfaceC5597e0M25784a8;
        InterfaceC5597e0<UniversalProfileGenerateAvatarUploadUrlResponseFragment.UploadFailureError> interfaceC5597e0M25784a9 = C5629u0.m25784a(null);
        this._generateUploadUrlErrorResponse = interfaceC5597e0M25784a9;
        this.generateUploadUrlErrorResponse = interfaceC5597e0M25784a9;
    }
}
