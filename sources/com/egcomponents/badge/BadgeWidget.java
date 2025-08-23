package com.egcomponents.badge;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.UDSBadge;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import n23.InterfaceC53628a;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import x23.BadgeInfo;
import x23.IconInfo;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: BadgeWidget.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R+\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/egcomponents/badge/BadgeWidget;", "Lcom/eg/android/ui/components/UDSBadge;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lx23/a;", "badge", "", "setImageDrawable", "(Lx23/a;)V", "onDetachedFromWindow", "()V", "badgeInfo", "i", "Lxs3/b;", "d", "Lkotlin/Lazy;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Ln23/a;", "<set-?>", "e", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Ln23/a;", "setViewModel", "(Ln23/a;)V", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class BadgeWidget extends UDSBadge {

    /* renamed from: f */
    public static final /* synthetic */ KProperty<Object>[] f46504f = {Reflection.m123844h(new MutablePropertyReference1Impl(BadgeWidget.class, "viewModel", "getViewModel()Lcom/egcomponents/badge/BadgeViewModel;", 0))};

    /* renamed from: g */
    public static final int f46505g = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy compositeDisposable;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty viewModel;

    /* compiled from: delegates.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, m122960d2 = {"com/expedia/bookings/util/DelegatesKt$notNullAndObservable$1", "Lcom/expedia/bookings/util/NotNullObservableProperty;", "newValue", "", "afterChange", "(Ljava/lang/Object;)V", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.egcomponents.badge.BadgeWidget$a */
    public static final class C9496a extends NotNullObservableProperty<InterfaceC53628a> {
        public C9496a() {
        }

        @Override // com.expedia.bookings.util.NotNullObservableProperty
        public void afterChange(InterfaceC53628a newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            InterfaceC53628a interfaceC53628a = newValue;
            BadgeWidget.this.getCompositeDisposable().mo25118a(interfaceC53628a.getHideBadge().subscribe(BadgeWidget.this.new C9497b()));
            BadgeWidget.this.getCompositeDisposable().mo25118a(interfaceC53628a.getBadgeInfo().subscribe(BadgeWidget.this.new C9498c()));
        }
    }

    /* compiled from: BadgeWidget.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.egcomponents.badge.BadgeWidget$b */
    public static final class C9497b<T> implements InterfaceC88517g {
        public C9497b() {
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Unit unit) {
            BadgeWidget.this.setVisibility(8);
        }
    }

    /* compiled from: BadgeWidget.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.egcomponents.badge.BadgeWidget$c */
    public static final class C9498c<T> implements InterfaceC88517g {
        public C9498c() {
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(BadgeInfo badgeInfo) throws Resources.NotFoundException {
            BadgeWidget.this.m37127i(badgeInfo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.compositeDisposable = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: n23.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BadgeWidget.m37126h();
            }
        });
        this.viewModel = new C9496a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C83961b getCompositeDisposable() {
        return (C83961b) this.compositeDisposable.getValue();
    }

    /* renamed from: h */
    public static final C83961b m37126h() {
        return new C83961b();
    }

    private final void setImageDrawable(BadgeInfo badge) {
        if (badge.getMarkId() != null) {
            setIconDrawable(C0149a.getDrawable(getContext(), badge.getMarkId().intValue()));
            setIconColor(null);
            return;
        }
        IconInfo iconInfo = badge.getIconInfo();
        if ((iconInfo != null ? iconInfo.getIconId() : null) != null) {
            setIconDrawable(C0149a.getDrawable(getContext(), badge.getIconInfo().getIconId().intValue()));
        } else {
            setIconDrawable(null);
        }
    }

    @NotNull
    public final InterfaceC53628a getViewModel() {
        return (InterfaceC53628a) this.viewModel.getValue(this, f46504f[0]);
    }

    /* renamed from: i */
    public final void m37127i(BadgeInfo badgeInfo) throws Resources.NotFoundException {
        setVisibility(8);
        if (badgeInfo != null) {
            updateStyle(badgeInfo.getStyle());
            setText(badgeInfo.getText());
            setImageDrawable(badgeInfo);
            setContentDescription(badgeInfo.getContentDescription());
            setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        getCompositeDisposable().m264282e();
        super.onDetachedFromWindow();
    }

    public final void setViewModel(@NotNull InterfaceC53628a interfaceC53628a) {
        Intrinsics.checkNotNullParameter(interfaceC53628a, "<set-?>");
        this.viewModel.setValue(this, f46504f[0], interfaceC53628a);
    }
}
