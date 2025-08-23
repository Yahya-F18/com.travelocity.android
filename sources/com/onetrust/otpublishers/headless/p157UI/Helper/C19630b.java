package com.onetrust.otpublishers.headless.p157UI.Helper;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19630b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p264g8.InterfaceC29070a;

@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/Helper/b;", "Lg8/a;", "T", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/fragment/app/Fragment;", "fragment", "Lkotlin/Function1;", "Landroid/view/View;", "viewBindingFactory", "<init>", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function1;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "getValue", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Lg8/a;", "binding", "Lg8/a;", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "Lkotlin/jvm/functions/Function1;", "getViewBindingFactory", "()Lkotlin/jvm/functions/Function1;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.Helper.b */
/* loaded from: classes11.dex */
public final class C19630b<T extends InterfaceC29070a> implements ReadOnlyProperty<Fragment, T> {

    /* renamed from: a */
    @NotNull
    public final Fragment f65214a;

    /* renamed from: b */
    @NotNull
    public final Function1<View, T> f65215b;

    /* renamed from: c */
    public T f65216c;

    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"com/onetrust/otpublishers/headless/UI/Helper/b$a", "Landroidx/lifecycle/h;", "Landroidx/lifecycle/x;", "owner", "", "onCreate", "(Landroidx/lifecycle/x;)V", "onDestroy", "Landroidx/lifecycle/k0;", "viewLifecycleOwnerLiveDataObserver", "Landroidx/lifecycle/k0;", "getViewLifecycleOwnerLiveDataObserver", "()Landroidx/lifecycle/k0;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.Helper.b$a */
    public static final class a implements InterfaceC4096h {

        /* renamed from: d */
        @NotNull
        public final InterfaceC4106k0<InterfaceC4149x> f65217d;

        /* renamed from: e */
        public final /* synthetic */ C19630b<T> f65218e;

        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"com/onetrust/otpublishers/headless/UI/Helper/b$a$a", "Landroidx/lifecycle/h;", "Landroidx/lifecycle/x;", "owner", "", "onDestroy", "(Landroidx/lifecycle/x;)V", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: com.onetrust.otpublishers.headless.UI.Helper.b$a$a, reason: collision with other inner class name */
        public static final class C89600a implements InterfaceC4096h {

            /* renamed from: d */
            public final /* synthetic */ C19630b<T> f65219d;

            public C89600a(C19630b<T> c19630b) {
                this.f65219d = c19630b;
            }

            @Override // androidx.view.InterfaceC4096h
            public void onDestroy(@NotNull InterfaceC4149x owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.f65219d.f65216c = null;
            }
        }

        public a(final C19630b<T> c19630b) {
            this.f65218e = c19630b;
            this.f65217d = new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.UI.Helper.a
                @Override // androidx.view.InterfaceC4106k0
                public final void onChanged(Object obj) {
                    C19630b.a.m55573a(c19630b, (InterfaceC4149x) obj);
                }
            };
        }

        /* renamed from: a */
        public static final void m55573a(C19630b this$0, InterfaceC4149x interfaceC4149x) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (interfaceC4149x == null) {
                return;
            }
            interfaceC4149x.getLifecycle().mo18743a(new C89600a(this$0));
        }

        @Override // androidx.view.InterfaceC4096h
        public void onCreate(@NotNull InterfaceC4149x owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.f65218e.f65214a.getViewLifecycleOwnerLiveData().m18670k(this.f65217d);
        }

        @Override // androidx.view.InterfaceC4096h
        public void onDestroy(@NotNull InterfaceC4149x owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.f65218e.f65214a.getViewLifecycleOwnerLiveData().mo18674o(this.f65217d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19630b(@NotNull Fragment fragment, @NotNull Function1<? super View, ? extends T> viewBindingFactory) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewBindingFactory, "viewBindingFactory");
        this.f65214a = fragment;
        this.f65215b = viewBindingFactory;
        fragment.getLifecycle().mo18743a(new a(this));
    }

    @Override // kotlin.properties.ReadOnlyProperty
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T getValue(@NotNull Fragment thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        T t14 = this.f65216c;
        if (t14 != null) {
            return t14;
        }
        AbstractC4126q lifecycle = this.f65214a.getViewLifecycleOwner().getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "fragment.viewLifecycleOwner.lifecycle");
        if (!lifecycle.getState().m18755b(AbstractC4126q.b.INITIALIZED)) {
            throw new IllegalStateException("Should not attempt to get bindings when Fragment views are destroyed.");
        }
        Function1<View, T> function1 = this.f65215b;
        View viewRequireView = thisRef.requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "thisRef.requireView()");
        T tInvoke = function1.invoke(viewRequireView);
        this.f65216c = tInvoke;
        return tInvoke;
    }
}
