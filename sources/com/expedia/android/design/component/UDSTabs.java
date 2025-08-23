package com.expedia.android.design.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTabs.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\nJ\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010 \u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\nJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b'\u0010%J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0010¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u00106\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0011\u00108\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b7\u00103R\u0011\u0010:\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b9\u00103¨\u0006;"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSTabs;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "addTabsFromXMLIfPresent", "()V", "Landroid/view/ViewGroup;", "getTabViewsParent", "()Landroid/view/ViewGroup;", "Landroidx/viewpager/widget/ViewPager;", "viewpager", "", "autoRefresh", "setupWithViewPager", "(Landroidx/viewpager/widget/ViewPager;Z)V", "onFinishInflate", "", "tabLabel", "Lcom/google/android/material/tabs/TabLayout$f;", "addAndGetTab", "(Ljava/lang/String;)Lcom/google/android/material/tabs/TabLayout$f;", "tab", "removeTab", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "removeAllTabs", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "getTabAt", "(I)Lcom/google/android/material/tabs/TabLayout$f;", "Lcom/google/android/material/tabs/TabLayout$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnTabSelectedListener", "(Lcom/google/android/material/tabs/TabLayout$d;)V", "clearOnTabSelectedListeners", "removeOnTabSelectedListener", "enabled", "setTabsEnabled", "(Z)V", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "Lcom/google/android/material/tabs/TabLayout;", "tabs", "Lcom/google/android/material/tabs/TabLayout;", "value", "getTabMode", "()I", "setTabMode", "(I)V", "tabMode", "getTabCount", "tabCount", "getSelectedTabPosition", "selectedTabPosition", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class UDSTabs extends FrameLayout {
    private final AttributeSet attrs;

    @NotNull
    private TabLayout tabs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSTabs(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        TabLayout tabLayout = new TabLayout(context, attributeSet);
        this.tabs = tabLayout;
        addView(tabLayout, 0);
    }

    private final void addTabsFromXMLIfPresent() {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        if (childCount >= 0) {
            int i14 = 0;
            while (true) {
                View childAt = getChildAt(i14);
                if (childAt instanceof TabItem) {
                    this.tabs.addView(childAt);
                    arrayList.add(childAt);
                }
                if (i14 == childCount) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            removeView((View) it.next());
        }
    }

    private final ViewGroup getTabViewsParent() {
        TabLayout tabLayout = this.tabs;
        if (tabLayout.getChildCount() == 1) {
            View childAt = this.tabs.getChildAt(0);
            if (childAt instanceof ViewGroup) {
                return (ViewGroup) childAt;
            }
        }
        return tabLayout;
    }

    public static /* synthetic */ void setupWithViewPager$default(UDSTabs uDSTabs, ViewPager viewPager, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupWithViewPager");
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        uDSTabs.setupWithViewPager(viewPager, z14);
    }

    @NotNull
    public final TabLayout.C19045f addAndGetTab(@NotNull String tabLabel) {
        Intrinsics.checkNotNullParameter(tabLabel, "tabLabel");
        TabLayout.C19045f c19045fM51708r = this.tabs.m51615F().m51708r(tabLabel);
        Intrinsics.checkNotNullExpressionValue(c19045fM51708r, "setText(...)");
        this.tabs.m51638i(c19045fM51708r);
        return c19045fM51708r;
    }

    public final void addOnTabSelectedListener(@NotNull TabLayout.InterfaceC19043d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.tabs.m51637h(listener);
    }

    public final void clearOnTabSelectedListeners() {
        this.tabs.m51648s();
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final int getSelectedTabPosition() {
        return this.tabs.getSelectedTabPosition();
    }

    public final TabLayout.C19045f getTabAt(int index) {
        return this.tabs.m51612C(index);
    }

    public final int getTabCount() {
        return this.tabs.getTabCount();
    }

    public final int getTabMode() {
        return this.tabs.getTabMode();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        addTabsFromXMLIfPresent();
    }

    public final void removeAllTabs() {
        this.tabs.m51618I();
    }

    public final void removeOnTabSelectedListener(@NotNull TabLayout.InterfaceC19043d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.tabs.m51620K(listener);
    }

    public final void removeTab(@NotNull TabLayout.C19045f tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.tabs.m51621L(tab);
    }

    public final void setTabMode(int i14) {
        this.tabs.setTabMode(i14);
    }

    public final void setTabsEnabled(boolean enabled) {
        ViewGroup tabViewsParent = getTabViewsParent();
        int childCount = tabViewsParent.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = tabViewsParent.getChildAt(i14);
            if (childAt != null) {
                childAt.setEnabled(enabled);
            }
        }
    }

    public final void setupWithViewPager(@NotNull ViewPager viewpager, boolean autoRefresh) {
        Intrinsics.checkNotNullParameter(viewpager, "viewpager");
        this.tabs.m51630U(viewpager, autoRefresh);
    }
}
