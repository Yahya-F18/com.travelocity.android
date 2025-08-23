package com.expedia.bookings.data.sdui.factory;

import com.expedia.bookings.data.sdui.element.SDUIAgeInputConfig;
import com.expedia.bookings.data.sdui.element.SDUIOption;
import com.expedia.bookings.data.sdui.element.SDUIStepInputConfig;
import com.expedia.bookings.data.sdui.element.SDUITravelerType;
import com.google.android.libraries.places.api.model.PlaceTypes;
import ge.EgdsSelect;
import ge.EgdsStepInputFields;
import ge.EgdsTravelerChildren;
import ie.EgdsTravelerSelectorRoom;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIStepInputConfigFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/factory/SDUIStepInputConfigFactoryImpl;", "Lcom/expedia/bookings/data/sdui/factory/SDUIStepInputConfigFactory;", "<init>", "()V", "Lie/l0;", PlaceTypes.ROOM, "", "Lcom/expedia/bookings/data/sdui/element/SDUIStepInputConfig;", "createSDUIStepInputConfig", "(Lie/l0;)Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIStepInputConfigFactoryImpl implements SDUIStepInputConfigFactory {
    @Override // com.expedia.bookings.data.sdui.factory.SDUIStepInputConfigFactory
    @NotNull
    public List<SDUIStepInputConfig> createSDUIStepInputConfig(@NotNull EgdsTravelerSelectorRoom room) {
        String label;
        List listM123527n;
        List<EgdsSelect.Option> listM88505d;
        EgdsTravelerChildren.AgeTemplate ageTemplate;
        Intrinsics.checkNotNullParameter(room, "room");
        EgdsStepInputFields egdsStepInputFields = room.getAdults().getEgdsStepInput().getEgdsStepInputFields();
        EgdsStepInputFields egdsStepInputFields2 = room.getChildren().getEgdsTraveler().getCount().getEgdsStepInputFields();
        EgdsTravelerChildren egdsTravelerChildren = room.getChildren().getEgdsTraveler().getEgdsTravelerChildren();
        EgdsSelect egdsSelect = (egdsTravelerChildren == null || (ageTemplate = egdsTravelerChildren.getAgeTemplate()) == null) ? null : ageTemplate.getEgdsSelect();
        SDUIStepInputConfig sDUIStepInputConfig = new SDUIStepInputConfig(SDUITravelerType.ADULT, egdsStepInputFields.getLabel(), null, egdsStepInputFields.getMin(), egdsStepInputFields.getMax(), egdsStepInputFields.getSubLabel(), null, 4, null);
        SDUITravelerType sDUITravelerType = SDUITravelerType.CHILD;
        String label2 = egdsStepInputFields2.getLabel();
        Integer min = egdsStepInputFields2.getMin();
        Integer max = egdsStepInputFields2.getMax();
        String subLabel = egdsStepInputFields2.getSubLabel();
        if (egdsSelect == null || (label = egdsSelect.getLabel()) == null) {
            label = "";
        }
        if (egdsSelect == null || (listM88505d = egdsSelect.m88505d()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<EgdsSelect.Option> list = listM88505d;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (EgdsSelect.Option option : list) {
                String label3 = option.getEgdsOption().getLabel();
                Boolean selected = option.getEgdsOption().getSelected();
                listM123527n.add(new SDUIOption(label3, selected != null ? selected.booleanValue() : false, option.getEgdsOption().getValue()));
            }
        }
        return C41063f.m123530q(sDUIStepInputConfig, new SDUIStepInputConfig(sDUITravelerType, label2, null, min, max, subLabel, new SDUIAgeInputConfig(label, listM123527n), 4, null));
    }
}
