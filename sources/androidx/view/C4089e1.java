package androidx.view;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p764y4.C84772a;
import p764y4.C84773b;
import p764y4.C84776e;
import xv3.InterfaceC84103o0;

/* compiled from: ViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0006¨\u0006\b"}, m122960d2 = {"Ly4/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly4/e;", "VIEW_MODEL_SCOPE_LOCK", "Landroidx/lifecycle/d1;", "Lxv3/o0;", "(Landroidx/lifecycle/d1;)Lxv3/o0;", "viewModelScope", "lifecycle-viewmodel_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.lifecycle.e1 */
/* loaded from: classes.dex */
public final class C4089e1 {

    /* renamed from: a */
    @NotNull
    public static final C84776e f22492a = new C84776e();

    @NotNull
    /* renamed from: a */
    public static final InterfaceC84103o0 m18680a(@NotNull AbstractC4086d1 abstractC4086d1) {
        C84772a c84772aM266795b;
        Intrinsics.checkNotNullParameter(abstractC4086d1, "<this>");
        synchronized (f22492a) {
            c84772aM266795b = (C84772a) abstractC4086d1.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c84772aM266795b == null) {
                c84772aM266795b = C84773b.m266795b();
                abstractC4086d1.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c84772aM266795b);
            }
        }
        return c84772aM266795b;
    }
}
