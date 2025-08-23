package tg3;

import androidx.compose.material.C2749h3;
import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5625s0;
import cg3.C8171a;
import gg3.InterfaceC29957b;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoverTabFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ltg3/a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "onResume", "", "s3", "()Z", "Landroidx/compose/material/h3;", "p3", "()Landroidx/compose/material/h3;", "snackbarState", "Law3/s0;", "q3", "()Law3/s0;", "spinnerVisibleState", "", "Lgg3/b;", "o3", "listState", "Lcg3/a;", "r3", "()Lcg3/a;", "trackingProvider", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tg3.a */
/* loaded from: classes6.dex */
public abstract class AbstractC72555a extends AbstractC4086d1 {
    @NotNull
    /* renamed from: o3 */
    public abstract InterfaceC5625s0<List<InterfaceC29957b>> mo228627o3();

    public abstract void onResume();

    @NotNull
    /* renamed from: p3 */
    public abstract C2749h3 getSnackbarState();

    @NotNull
    /* renamed from: q3 */
    public abstract InterfaceC5625s0<Boolean> mo228629q3();

    @NotNull
    /* renamed from: r3 */
    public abstract C8171a getTrackingProvider();

    /* renamed from: s3 */
    public abstract boolean mo228631s3();
}
