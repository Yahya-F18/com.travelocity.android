package p255g;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p255g.AbstractC28646a;

/* compiled from: ActivityResultContracts.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lg/l;", "Lg/a;", "", "", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "d", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "", "resultCode", CancelUrlParams.intent, PhoneLaunchActivity.TAG, "(ILandroid/content/Intent;)Ljava/lang/Boolean;", "Lg/a$a;", "e", "(Landroid/content/Context;Ljava/lang/String;)Lg/a$a;", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g.l */
/* loaded from: classes.dex */
public final class C28657l extends AbstractC28646a<String, Boolean> {
    @Override // p255g.AbstractC28646a
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo18220a(@NotNull Context context, @NotNull String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return C28656k.INSTANCE.m85395a(new String[]{input});
    }

    @Override // p255g.AbstractC28646a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC28646a.a<Boolean> mo85360b(@NotNull Context context, @NotNull String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        if (C0149a.checkSelfPermission(context, input) == 0) {
            return new AbstractC28646a.a<>(Boolean.TRUE);
        }
        return null;
    }

    @Override // p255g.AbstractC28646a
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Boolean mo18221c(int resultCode, Intent intent) {
        if (intent == null || resultCode != -1) {
            return Boolean.FALSE;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        boolean z14 = false;
        if (intArrayExtra != null) {
            int length = intArrayExtra.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    break;
                }
                if (intArrayExtra[i14] == 0) {
                    z14 = true;
                    break;
                }
                i14++;
            }
        }
        return Boolean.valueOf(z14);
    }
}
