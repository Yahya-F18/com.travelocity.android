package c33;

import android.content.Context;
import android.view.View;
import fu2.Action;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGEventRecommendationViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R,\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lc33/d;", "", "", "getTripItemId", "()Ljava/lang/String;", "tripItemId", "getTripViewId", "tripViewId", "Lkotlin/Function3;", "Landroid/content/Context;", "Lfu2/a;", "Landroid/view/View;", "", "getOpenUrl", "()Lkotlin/jvm/functions/Function3;", "openUrl", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c33.d */
/* loaded from: classes3.dex */
public interface InterfaceC7480d {
    @NotNull
    Function3<Context, Action, View, Unit> getOpenUrl();

    String getTripItemId();

    String getTripViewId();
}
