package com.expedia.android.maps.viewmodel;

import com.expedia.android.maps.EGTileProto;
import com.expedia.android.maps.api.PushDataAction;
import com.expedia.android.maps.api.configuration.Tilesets;
import com.expedia.android.maps.extensions.api.EGTileProtoExtensionKt;
import com.expedia.android.maps.externalConfig.TileServerAPI;
import com.expedia.android.maps.externalConfig.TileServerService;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: EGMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.viewmodel.EGMapViewModel$getTile$1", m123675f = "EGMapViewModel.kt", m123676l = {639}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGMapViewModel$getTile$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

    /* renamed from: $x */
    final /* synthetic */ int f46931$x;

    /* renamed from: $y */
    final /* synthetic */ int f46932$y;

    /* renamed from: $z */
    final /* synthetic */ int f46933$z;
    int label;
    final /* synthetic */ EGMapViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGMapViewModel$getTile$1(EGMapViewModel eGMapViewModel, int i14, int i15, int i16, Continuation<? super EGMapViewModel$getTile$1> continuation) {
        super(2, continuation);
        this.this$0 = eGMapViewModel;
        this.f46933$z = i14;
        this.f46931$x = i15;
        this.f46932$y = i16;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EGMapViewModel$getTile$1(this.this$0, this.f46933$z, this.f46931$x, this.f46932$y, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EGMapViewModel$getTile$1 eGMapViewModel$getTile$1;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            int minZoomTileServer = this.this$0.configuration.getTileServerConfiguration().getMinZoomTileServer();
            Tilesets tileset = this.this$0.configuration.getTileServerConfiguration().getTileset();
            long timeout = this.this$0.configuration.getTileServerConfiguration().getTimeout();
            Map<String, String> query = this.this$0.configuration.getTileServerConfiguration().getQuery();
            Map<Integer, Map<String, String>> queryByZoom = this.this$0.configuration.getTileServerConfiguration().getQueryByZoom();
            Map<String, String> mapM123590j = queryByZoom != null ? queryByZoom.get(Boxing.m123672d(this.f46933$z)) : null;
            if (query == null) {
                query = C41077t.m123590j();
            }
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            Map<String, String> mapM123597q = C41077t.m123597q(query, mapM123590j);
            if (this.f46933$z >= minZoomTileServer) {
                TileServerService tileServerService$com_expedia_android_maps = TileServerAPI.INSTANCE.getTileServerService$com_expedia_android_maps(timeout);
                String lowerCase = tileset.toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                int i15 = this.f46933$z;
                int i16 = this.f46931$x;
                int i17 = this.f46932$y;
                this.label = 1;
                eGMapViewModel$getTile$1 = this;
                obj = tileServerService$com_expedia_android_maps.getTile(lowerCase, i15, i16, i17, mapM123597q, eGMapViewModel$getTile$1);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            }
            return Unit.f159932a;
        }
        if (i14 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        eGMapViewModel$getTile$1 = this;
        EGTileProto.EGTile eGTile = (EGTileProto.EGTile) obj;
        List<EGTileProto.EGTile.Feature> featuresList = eGTile.getContent().getFeaturesList();
        List<String> constantsList = eGTile.getDictionary().getConstantsList();
        Intrinsics.m123812g(featuresList);
        if (!featuresList.isEmpty()) {
            List<EGTileProto.EGTile.Feature> list = featuresList;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (EGTileProto.EGTile.Feature feature : list) {
                Intrinsics.m123812g(feature);
                Intrinsics.m123812g(constantsList);
                arrayList.add(EGTileProtoExtensionKt.toMapFeature(feature, constantsList));
            }
            eGMapViewModel$getTile$1.this$0.mapFeatureManager.pushTileServerData(arrayList, PushDataAction.MERGE);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((EGMapViewModel$getTile$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
