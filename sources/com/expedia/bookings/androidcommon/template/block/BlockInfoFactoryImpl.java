package com.expedia.bookings.androidcommon.template.block;

import com.expedia.bookings.data.template.BlockInfo;
import com.expedia.bookings.data.template.BlockType;
import com.expedia.bookings.data.template.BlockTypeHelper;
import com.expedia.bookings.data.template.TemplateComponentMetadata;
import com.expedia.cars.utils.CarsTestingTags;
import com.p063eg.android.core.template.models.TemplateComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlockInfoFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/template/block/BlockInfoFactoryImpl;", "Lcom/expedia/bookings/androidcommon/template/block/BlockInfoFactory;", "helper", "Lcom/expedia/bookings/data/template/BlockTypeHelper;", "<init>", "(Lcom/expedia/bookings/data/template/BlockTypeHelper;)V", "createBlocks", "", "Lcom/expedia/bookings/data/template/BlockInfo;", CarsTestingTags.CHECKBOX_COMPONENT, "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class BlockInfoFactoryImpl implements BlockInfoFactory {
    public static final int $stable = 8;

    @NotNull
    private final BlockTypeHelper helper;

    public BlockInfoFactoryImpl(@NotNull BlockTypeHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.BlockInfoFactory
    @NotNull
    public List<BlockInfo> createBlocks(@NotNull Object component) {
        List<BlockInfo> listM123527n;
        String type;
        Map mapM123590j;
        String type2;
        Intrinsics.checkNotNullParameter(component, "component");
        BlockInfo blockInfo = null;
        if (!(component instanceof TemplateComponent)) {
            if (!(component instanceof com.expedia.bookings.data.template.TemplateComponent)) {
                return C41063f.m123527n();
            }
            com.expedia.bookings.data.template.TemplateComponent templateComponent = (com.expedia.bookings.data.template.TemplateComponent) component;
            BlockType blockTypeBlockTypeOrNull = this.helper.blockTypeOrNull(templateComponent.getType());
            List<com.expedia.bookings.data.template.TemplateComponent> children = templateComponent.getChildren();
            if (children != null) {
                listM123527n = new ArrayList<>();
                Iterator<T> it = children.iterator();
                while (it.hasNext()) {
                    C41068k.m123544E(listM123527n, createBlocks((com.expedia.bookings.data.template.TemplateComponent) it.next()));
                }
            } else {
                listM123527n = null;
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            if (blockTypeBlockTypeOrNull != null) {
                TemplateComponentMetadata metadata = templateComponent.getMetadata();
                if (metadata == null || (type = metadata.getId()) == null) {
                    type = templateComponent.getType();
                }
                blockInfo = new BlockInfo(type, blockTypeBlockTypeOrNull, (Map) null, 4, (DefaultConstructorMarker) null);
            }
            return blockInfo != null ? CollectionsKt.m123319V0(C41062e.m123518e(blockInfo), listM123527n) : listM123527n;
        }
        TemplateComponent templateComponent2 = (TemplateComponent) component;
        BlockType blockTypeBlockTypeOrNull2 = this.helper.blockTypeOrNull(templateComponent2.getType());
        Map<String, Object> config = templateComponent2.getConfig();
        if (config != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : config.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                arrayList.add(TuplesKt.m122991a((String) entry2.getKey(), String.valueOf(entry2.getValue())));
            }
            mapM123590j = C41077t.m123602v(arrayList);
        } else {
            mapM123590j = null;
        }
        if (mapM123590j == null) {
            mapM123590j = C41077t.m123590j();
        }
        List<TemplateComponent> children2 = templateComponent2.getChildren();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it4 = children2.iterator();
        while (it4.hasNext()) {
            C41068k.m123544E(arrayList2, createBlocks((TemplateComponent) it4.next()));
        }
        if (blockTypeBlockTypeOrNull2 != null) {
            com.p063eg.android.core.template.models.TemplateComponentMetadata metadata2 = templateComponent2.getMetadata();
            if (metadata2 == null || (type2 = metadata2.getId()) == null) {
                type2 = templateComponent2.getType();
            }
            blockInfo = new BlockInfo(type2, blockTypeBlockTypeOrNull2, mapM123590j);
        }
        return blockInfo != null ? CollectionsKt.m123319V0(C41062e.m123518e(blockInfo), arrayList2) : arrayList2;
    }
}
