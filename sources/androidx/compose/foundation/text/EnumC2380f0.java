package androidx.compose.foundation.text;

import android.R;
import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;

/* compiled from: ContextMenu.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/foundation/text/f0;", "", "", "stringId", "<init>", "(Ljava/lang/String;II)V", "", "b", "(Landroidx/compose/runtime/a;I)Ljava/lang/String;", "d", "I", "e", PhoneLaunchActivity.TAG, "g", "h", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.f0 */
/* loaded from: classes.dex */
public enum EnumC2380f0 {
    Cut(R.string.cut),
    Copy(R.string.copy),
    Paste(R.string.paste),
    SelectAll(R.string.selectAll);


    /* renamed from: d, reason: from kotlin metadata */
    public final int stringId;

    EnumC2380f0(int i14) {
        this.stringId = i14;
    }

    @NotNull
    /* renamed from: b */
    public final String m8979b(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-309609081, i14, -1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (ContextMenu.android.kt:89)");
        }
        String strM223057b = C71330i.m223057b(this.stringId, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return strM223057b;
    }
}
