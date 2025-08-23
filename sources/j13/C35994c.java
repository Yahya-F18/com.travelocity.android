package j13;

import android.app.Activity;
import android.content.IntentSender;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.auth.api.identity.SignInPassword;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaveCredentialsService.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lj13/c;", "Lj13/a;", "<init>", "()V", "Lkotlin/Pair;", "", "credentials", "", "d", "(Lkotlin/Pair;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/google/android/gms/auth/api/identity/SavePasswordRequest;", "Lcom/google/android/gms/auth/api/identity/SavePasswordRequest;", ReqResponseLog.KEY_REQUEST, "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: j13.c */
/* loaded from: classes3.dex */
public final class C35994c implements InterfaceC35992a {

    /* renamed from: a, reason: from kotlin metadata */
    public AppCompatActivity activity;

    /* renamed from: b, reason: from kotlin metadata */
    public SavePasswordRequest request;

    /* compiled from: SaveCredentialsService.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lcom/google/android/gms/auth/api/identity/SavePasswordResult;", "kotlin.jvm.PlatformType", "result", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/auth/api/identity/SavePasswordResult;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: j13.c$a */
    public static final class a extends Lambda implements Function1<SavePasswordResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AppCompatActivity f137899d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AppCompatActivity appCompatActivity) {
            super(1);
            this.f137899d = appCompatActivity;
        }

        /* renamed from: a */
        public final void m107713a(SavePasswordResult savePasswordResult) throws IntentSender.SendIntentException {
            this.f137899d.startIntentSenderForResult(savePasswordResult.getPendingIntent().getIntentSender(), 0, null, 0, 0, 0, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SavePasswordResult savePasswordResult) throws IntentSender.SendIntentException {
            m107713a(savePasswordResult);
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m107712c(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // j13.InterfaceC35992a
    /* renamed from: b */
    public void mo107709b(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // j13.InterfaceC35992a
    /* renamed from: d */
    public void mo107710d(Pair<String, String> credentials) {
        if (credentials != null) {
            SavePasswordRequest savePasswordRequestBuild = SavePasswordRequest.builder().setSignInPassword(new SignInPassword(credentials.m122970e(), credentials.m122971f())).build();
            this.request = savePasswordRequestBuild;
            AppCompatActivity appCompatActivity = this.activity;
            if (appCompatActivity == null || savePasswordRequestBuild == null) {
                return;
            }
            Task<SavePasswordResult> taskSavePassword = Identity.getCredentialSavingClient((Activity) appCompatActivity).savePassword(savePasswordRequestBuild);
            final a aVar = new a(appCompatActivity);
            taskSavePassword.addOnSuccessListener(new OnSuccessListener() { // from class: j13.b
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    C35994c.m107712c(aVar, obj);
                }
            });
        }
    }
}
