package a13;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import c13.InterfaceC7375a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialModule.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H&¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H&¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u0005H&¢\u0006\u0004\b\u001f\u0010\u0014¨\u0006 "}, m122960d2 = {"La13/a;", "", "Lkotlin/Pair;", "", "credentials", "", "d", "(Lkotlin/Pair;)V", "Lc13/a;", "handler", PhoneLaunchActivity.TAG, "(Lc13/a;)V", "k", "j", "g", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "i", "()V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroid/content/Intent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "e", "h", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: a13.a */
/* loaded from: classes3.dex */
public interface InterfaceC0113a {
    /* renamed from: a */
    void mo335a(int requestCode, int resultCode, Intent data);

    /* renamed from: b */
    void mo336b(@NotNull AppCompatActivity activity);

    /* renamed from: c */
    void mo337c(int resultCode, Intent data);

    /* renamed from: d */
    void mo338d(Pair<String, String> credentials);

    /* renamed from: e */
    void mo339e();

    /* renamed from: f */
    void mo340f(@NotNull InterfaceC7375a handler);

    /* renamed from: g */
    void mo341g(@NotNull InterfaceC7375a handler);

    /* renamed from: h */
    void mo342h();

    /* renamed from: i */
    void mo343i();

    /* renamed from: j */
    void mo344j(@NotNull InterfaceC7375a handler);

    /* renamed from: k */
    void mo345k(@NotNull InterfaceC7375a handler);
}
