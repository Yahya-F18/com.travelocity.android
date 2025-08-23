package com.expedia.android.maps.google;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import com.expedia.android.maps.viewmodel.MapUIStateKt;
import com.google.android.gms.maps.GoogleMap;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import xv3.InterfaceC84103o0;

/* compiled from: GoogleMapWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Lcom/google/android/gms/maps/GoogleMap;", "map", "", "<anonymous>", "(Lxv3/o0;Lcom/google/android/gms/maps/GoogleMap;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.google.GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1", m123675f = "GoogleMapWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1 extends SuspendLambda implements Function3<InterfaceC84103o0, GoogleMap, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC42755d $density;
    final /* synthetic */ InterfaceC53449i1<InterfaceC2006f1> $lastPaddingUpdate$delegate;
    final /* synthetic */ EnumC42771t $layoutDirection;
    final /* synthetic */ int $mapHeight;
    final /* synthetic */ boolean $mapIsLoaded;
    final /* synthetic */ int $mapWidth;
    final /* synthetic */ Function0<Unit> $onPaddingUpdate;
    final /* synthetic */ int $paddingUpdates;
    final /* synthetic */ InterfaceC2006f1 $paddingValues;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1(boolean z14, InterfaceC2006f1 interfaceC2006f1, EnumC42771t enumC42771t, InterfaceC53449i1<InterfaceC2006f1> interfaceC53449i1, InterfaceC42755d interfaceC42755d, int i14, int i15, int i16, Function0<Unit> function0, Continuation<? super GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1> continuation) {
        super(3, continuation);
        this.$mapIsLoaded = z14;
        this.$paddingValues = interfaceC2006f1;
        this.$layoutDirection = enumC42771t;
        this.$lastPaddingUpdate$delegate = interfaceC53449i1;
        this.$density = interfaceC42755d;
        this.$mapWidth = i14;
        this.$mapHeight = i15;
        this.$paddingUpdates = i16;
        this.$onPaddingUpdate = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(int i14, InterfaceC2006f1 interfaceC2006f1, EnumC42771t enumC42771t, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC2006f1 interfaceC2006f12) {
        interfaceC53449i1.setValue(interfaceC2006f12);
        if (i14 != 0 || !MapUIStateKt.isEmpty(interfaceC2006f1, enumC42771t)) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC2006f1 interfaceC2006f1;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        GoogleMap googleMap = (GoogleMap) this.L$0;
        if (this.$mapIsLoaded && (interfaceC2006f1 = this.$paddingValues) != null && !MapUIStateKt.isEqual(interfaceC2006f1, GoogleMapWrapperKt.GoogleMapPaddingWrapper$lambda$29(this.$lastPaddingUpdate$delegate), this.$layoutDirection)) {
            final InterfaceC2006f1 interfaceC2006f12 = this.$paddingValues;
            final EnumC42771t enumC42771t = this.$layoutDirection;
            InterfaceC42755d interfaceC42755d = this.$density;
            int i14 = this.$mapWidth;
            int i15 = this.$mapHeight;
            final int i16 = this.$paddingUpdates;
            final Function0<Unit> function0 = this.$onPaddingUpdate;
            final InterfaceC53449i1<InterfaceC2006f1> interfaceC53449i1 = this.$lastPaddingUpdate$delegate;
            EGGoogleMapExtensionsKt.setPadding(googleMap, interfaceC2006f12, enumC42771t, interfaceC42755d, i14, i15, new Function1() { // from class: com.expedia.android.maps.google.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1.invokeSuspend$lambda$1$lambda$0(i16, interfaceC2006f12, enumC42771t, function0, interfaceC53449i1, (InterfaceC2006f1) obj2);
                }
            });
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, GoogleMap googleMap, Continuation<? super Unit> continuation) {
        GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1 googleMapWrapperKt$GoogleMapPaddingWrapper$1$1 = new GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1(this.$mapIsLoaded, this.$paddingValues, this.$layoutDirection, this.$lastPaddingUpdate$delegate, this.$density, this.$mapWidth, this.$mapHeight, this.$paddingUpdates, this.$onPaddingUpdate, continuation);
        googleMapWrapperKt$GoogleMapPaddingWrapper$1$1.L$0 = googleMap;
        return googleMapWrapperKt$GoogleMapPaddingWrapper$1$1.invokeSuspend(Unit.f159932a);
    }
}
