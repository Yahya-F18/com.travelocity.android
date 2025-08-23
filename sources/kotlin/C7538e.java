package kotlin;

import android.view.View;
import android.view.ViewGroup;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultEGLayoutInflater.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lc53/e;", "Lc53/k;", "<init>", "()V", "", "resId", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "attachToRoot", "Landroid/view/View;", "inflate", "(ILandroid/view/ViewGroup;Z)Landroid/view/View;", "b", "Lc53/k;", "delegate", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.e */
/* loaded from: classes3.dex */
public final class C7538e implements InterfaceC7546k {

    /* renamed from: a */
    @NotNull
    public static final C7538e f38854a = new C7538e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC7546k delegate = C7547l.f38870a;

    /* renamed from: c */
    public static final int f38856c = 8;

    @Override // kotlin.InterfaceC7546k
    @NotNull
    public View inflate(int resId, @NotNull ViewGroup parent, boolean attachToRoot) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return delegate.inflate(resId, parent, attachToRoot);
    }
}
