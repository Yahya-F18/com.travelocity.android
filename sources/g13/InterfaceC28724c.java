package g13;

import android.content.Context;
import android.content.Intent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import t03.C71320v;

/* compiled from: GoogleWrapper.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJM\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lg13/c;", "", "Landroid/content/Context;", "context", "", "googleClientId", "Landroid/content/Intent;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "data", "Lkotlin/Function1;", "", "onSuccess", "Lt03/v;", "onError", "Lkotlin/Function0;", "onCancelled", "b", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "signOut", "()V", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: g13.c */
/* loaded from: classes3.dex */
public interface InterfaceC28724c {
    @NotNull
    /* renamed from: a */
    Intent mo85625a(@NotNull Context context, @NotNull String googleClientId);

    /* renamed from: b */
    void mo85626b(@NotNull Intent data, @NotNull Function1<? super GoogleSignInAccount, Unit> onSuccess, @NotNull Function1<? super C71320v, Unit> onError, @NotNull Function0<Unit> onCancelled);

    /* renamed from: c */
    GoogleSignInAccount mo85627c(@NotNull Context context);

    void signOut();
}
