package com.expedia.packages.udpContainer.view;

import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewState;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPToolbarData;
import du3.C23268a;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: PackageUDPComposeRoot.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$PackageUDPComposeRoot$2$1", m123675f = "PackageUDPComposeRoot.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackageUDPComposeRootKt$PackageUDPComposeRoot$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53434f1 $headerHeight$delegate;
    final /* synthetic */ InterfaceC53429e1 $headerOffset$delegate;
    final /* synthetic */ InterfaceC53426d3<PackageUDPContainerViewState> $state$delegate;
    final /* synthetic */ InterfaceC53449i1<String> $toolbarSubtitle$delegate;
    final /* synthetic */ InterfaceC53449i1<String> $toolbarTitle$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageUDPComposeRootKt$PackageUDPComposeRoot$2$1(InterfaceC53434f1 interfaceC53434f1, InterfaceC53429e1 interfaceC53429e1, InterfaceC53426d3<PackageUDPContainerViewState> interfaceC53426d3, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12, Continuation<? super PackageUDPComposeRootKt$PackageUDPComposeRoot$2$1> continuation) {
        super(2, continuation);
        this.$headerHeight$delegate = interfaceC53434f1;
        this.$headerOffset$delegate = interfaceC53429e1;
        this.$state$delegate = interfaceC53426d3;
        this.$toolbarTitle$delegate = interfaceC53449i1;
        this.$toolbarSubtitle$delegate = interfaceC53449i12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackageUDPComposeRootKt$PackageUDPComposeRoot$2$1(this.$headerHeight$delegate, this.$headerOffset$delegate, this.$state$delegate, this.$toolbarTitle$delegate, this.$toolbarSubtitle$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (this.$headerHeight$delegate.getIntValue() > this.$headerOffset$delegate.mo12771a()) {
            InterfaceC53449i1<String> interfaceC53449i1 = this.$toolbarTitle$delegate;
            PackageUDPToolbarData toolbarData = PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$0(this.$state$delegate).getToolbarData();
            String title = toolbarData != null ? toolbarData.getTitle() : null;
            if (title == null) {
                title = "";
            }
            interfaceC53449i1.setValue(title);
            InterfaceC53449i1<String> interfaceC53449i12 = this.$toolbarSubtitle$delegate;
            PackageUDPToolbarData toolbarData2 = PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$0(this.$state$delegate).getToolbarData();
            String subtitle = toolbarData2 != null ? toolbarData2.getSubtitle() : null;
            interfaceC53449i12.setValue(subtitle != null ? subtitle : "");
        } else {
            this.$toolbarTitle$delegate.setValue("");
            this.$toolbarSubtitle$delegate.setValue("");
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PackageUDPComposeRootKt$PackageUDPComposeRoot$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
