package kotlin;

import android.view.View;
import android.view.ViewGroup;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGLayoutInflater.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lc53/k;", "", "", "resId", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "attachToRoot", "Landroid/view/View;", "inflate", "(ILandroid/view/ViewGroup;Z)Landroid/view/View;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.k */
/* loaded from: classes3.dex */
public interface InterfaceC7546k {

    /* compiled from: EGLayoutInflater.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c53.k$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ View m31531a(InterfaceC7546k interfaceC7546k, int i14, ViewGroup viewGroup, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflate");
            }
            if ((i15 & 4) != 0) {
                z14 = false;
            }
            return interfaceC7546k.inflate(i14, viewGroup, z14);
        }
    }

    @NotNull
    View inflate(int resId, @NotNull ViewGroup parent, boolean attachToRoot);
}
