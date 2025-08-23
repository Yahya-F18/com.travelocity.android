package p255g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.provider.MediaStore;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p224f.C26147e;
import p255g.AbstractC28646a;
import p255g.C28655j;

/* compiled from: ActivityResultContracts.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 \u00192\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u00030\u0001:\u0001\u0017B\u0011\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0011\u001a\u0015\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u0003\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lg/h;", "Lg/a;", "Lf/e;", "", "Landroid/net/Uri;", "Lkotlin/jvm/JvmSuppressWildcards;", "", "maxItems", "<init>", "(I)V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "d", "(Landroid/content/Context;Lf/e;)Landroid/content/Intent;", "Lg/a$a;", "e", "(Landroid/content/Context;Lf/e;)Lg/a$a;", "resultCode", CancelUrlParams.intent, PhoneLaunchActivity.TAG, "(ILandroid/content/Intent;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: g.h */
/* loaded from: classes.dex */
public class C28653h extends AbstractC28646a<C26147e, List<Uri>> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int maxItems;

    public C28653h(int i14) {
        this.maxItems = i14;
        if (i14 <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }

    @Override // p255g.AbstractC28646a
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo18220a(@NotNull Context context, @NotNull C26147e input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        C28655j.Companion companion = C28655j.INSTANCE;
        if (companion.m85390g()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(companion.m85386c(input.getMediaType()));
            if (this.maxItems > MediaStore.getPickImagesMaxLimit()) {
                throw new IllegalArgumentException("Max items must be less or equals MediaStore.getPickImagesMaxLimit()");
            }
            intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", this.maxItems);
            return intent;
        }
        if (companion.m85389f(context)) {
            ResolveInfo resolveInfoM85385b = companion.m85385b(context);
            if (resolveInfoM85385b == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo = resolveInfoM85385b.activityInfo;
            Intent intent2 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
            intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
            intent2.setType(companion.m85386c(input.getMediaType()));
            intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", this.maxItems);
            return intent2;
        }
        if (!companion.m85387d(context)) {
            Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent3.setType(companion.m85386c(input.getMediaType()));
            intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            if (intent3.getType() == null) {
                intent3.setType("*/*");
                intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent3;
        }
        ResolveInfo resolveInfoM85384a = companion.m85384a(context);
        if (resolveInfoM85384a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ActivityInfo activityInfo2 = resolveInfoM85384a.activityInfo;
        Intent intent4 = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
        intent4.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
        intent4.putExtra("com.google.android.gms.provider.extra.PICK_IMAGES_MAX", this.maxItems);
        return intent4;
    }

    @Override // p255g.AbstractC28646a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AbstractC28646a.a<List<Uri>> mo85360b(@NotNull Context context, @NotNull C26147e input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return null;
    }

    @Override // p255g.AbstractC28646a
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final List<Uri> mo18221c(int resultCode, Intent intent) {
        List<Uri> listM85368a;
        if (resultCode != -1) {
            intent = null;
        }
        return (intent == null || (listM85368a = C28649d.INSTANCE.m85368a(intent)) == null) ? C41063f.m123527n() : listM85368a;
    }
}
