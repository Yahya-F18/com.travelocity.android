package com.google.android.libraries.places.widget.kotlin;

import androidx.annotation.RecentlyNonNull;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.AutocompleteSupportFragment;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zv3.C88759r;
import zv3.InterfaceC88761t;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/google/android/libraries/places/widget/AutocompleteSupportFragment;", "Law3/i;", "Lcom/google/android/libraries/places/widget/kotlin/PlaceSelectionResult;", "placeSelectionEvents", "(Lcom/google/android/libraries/places/widget/AutocompleteSupportFragment;)Law3/i;", "java.com.google.android.libraries.places.widget.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class AutocompleteSupportFragmentKt {

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzv3/t;", "Lcom/google/android/libraries/places/widget/kotlin/PlaceSelectionResult;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.google.android.libraries.places.widget.kotlin.AutocompleteSupportFragmentKt$placeSelectionEvents$1", m123675f = "AutocompleteSupportFragment.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: com.google.android.libraries.places.widget.kotlin.AutocompleteSupportFragmentKt$placeSelectionEvents$1 */
    final class C188171 extends SuspendLambda implements Function2 {
        int zza;
        final /* synthetic */ AutocompleteSupportFragment zzb;
        private /* synthetic */ Object zzc;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C188171(AutocompleteSupportFragment autocompleteSupportFragment, Continuation continuation) {
            super(2, continuation);
            this.zzb = autocompleteSupportFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C188171 c188171 = new C188171(this.zzb, continuation);
            c188171.zzc = obj;
            return c188171;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C188171) create((InterfaceC88761t) obj, (Continuation) obj2)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.zza;
            ResultKt.m122984b(obj);
            if (i14 == 0) {
                final InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.zzc;
                this.zzb.setOnPlaceSelectedListener(new PlaceSelectionListener() { // from class: com.google.android.libraries.places.widget.kotlin.AutocompleteSupportFragmentKt.placeSelectionEvents.1.1
                    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
                    public void onError(@RecentlyNonNull Status status) {
                        Intrinsics.checkNotNullParameter(status, "status");
                        interfaceC88761t.mo136338j(new PlaceSelectionError(status));
                    }

                    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
                    public void onPlaceSelected(@RecentlyNonNull Place place) {
                        Intrinsics.checkNotNullParameter(place, "place");
                        interfaceC88761t.mo136338j(new PlaceSelectionSuccess(place));
                    }
                });
                zza zzaVar = new zza(this.zzb);
                this.zza = 1;
                if (C88759r.m278961a(interfaceC88761t, zzaVar, this) == objM68194g) {
                    return objM68194g;
                }
            }
            return Unit.f159932a;
        }
    }

    @NotNull
    public static final InterfaceC5604i<PlaceSelectionResult> placeSelectionEvents(@RecentlyNonNull AutocompleteSupportFragment autocompleteSupportFragment) {
        Intrinsics.checkNotNullParameter(autocompleteSupportFragment, "<this>");
        return C5608k.m25684e(new C188171(autocompleteSupportFragment, null));
    }
}
