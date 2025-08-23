package qh0;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import gg0.C29929g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xh0.InterfaceC82988r;

/* compiled from: JetpackViewAttributesProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lqh0/d;", "Lxh0/r;", "<init>", "()V", "Landroid/view/View;", "view", "", "", "", C20314k.a.f69536h, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;Ljava/util/Map;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "child", "b", "(Landroid/view/View;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;)Ljava/lang/String;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: qh0.d */
/* loaded from: classes17.dex */
public final class C62357d implements InterfaceC82988r {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewParent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // xh0.InterfaceC82988r
    /* renamed from: a */
    public void mo194390a(@NotNull View view, @NotNull Map<String, Object> attributes) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        for (RecyclerView parent = view.getParent(); parent != 0; parent = parent.getParent()) {
            if ((parent instanceof RecyclerView) && view != null && m194391b(view)) {
                attributes.put("action.target.parent.index", Integer.valueOf(parent.getChildAdapterPosition(view)));
                attributes.put("action.target.parent.classname", parent.getClass().getCanonicalName());
                attributes.put("action.target.parent.resource_id", m194392c(parent));
                return;
            }
            view = parent instanceof View ? parent : null;
        }
    }

    /* renamed from: b */
    public final boolean m194391b(View child) {
        return child.getLayoutParams() instanceof RecyclerView.C4679q;
    }

    /* renamed from: c */
    public final String m194392c(View view) throws Resources.NotFoundException {
        try {
            String resourceEntryName = view.getResources().getResourceEntryName(view.getId());
            return resourceEntryName == null ? m194393d(view) : resourceEntryName;
        } catch (Resources.NotFoundException unused) {
            return this.m194393d(view);
        }
    }

    /* renamed from: d */
    public final String m194393d(View view) {
        return "0x" + C29929g.m89300b(view.getId());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return Intrinsics.m123810e(C62357d.class, other != null ? other.getClass() : null);
    }

    public int hashCode() {
        return C62357d.class.hashCode();
    }
}
