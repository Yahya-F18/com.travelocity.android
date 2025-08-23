package e13;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import c13.InterfaceC7375a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\bJ!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Le13/a;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "d", "()V", "Lc13/a;", "handler", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc13/a;)V", "signOut", "", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: e13.a */
/* loaded from: classes3.dex */
public interface InterfaceC23842a {
    /* renamed from: a */
    void mo70110a(@NotNull InterfaceC7375a handler);

    /* renamed from: b */
    void mo70111b(@NotNull AppCompatActivity activity);

    /* renamed from: c */
    void mo70112c(int resultCode, Intent data);

    /* renamed from: d */
    void mo70113d();

    void signOut();
}
