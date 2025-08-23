package ik0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewInflaterProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lik0/a;", "Lik0/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "resource", "Landroid/view/ViewGroup;", "root", "", "attachRoot", "Landroid/view/View;", "inflate", "(ILandroid/view/ViewGroup;Z)Landroid/view/View;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ik0.a */
/* loaded from: classes17.dex */
public final class C34840a implements InterfaceC34841b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C34840a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // ik0.InterfaceC34841b
    @NotNull
    public View inflate(int resource, ViewGroup root, boolean attachRoot) {
        View viewInflate = LayoutInflater.from(this.context).inflate(resource, root, attachRoot);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(resource, root, attachRoot)");
        return viewInflate;
    }
}
