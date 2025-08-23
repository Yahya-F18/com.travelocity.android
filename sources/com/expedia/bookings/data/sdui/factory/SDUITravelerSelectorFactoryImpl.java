package com.expedia.bookings.data.sdui.factory;

import com.expedia.bookings.data.sdui.element.SDUIRoomsTravelerSelector;
import com.expedia.bookings.data.sdui.element.SDUIStepInputConfig;
import com.expedia.bookings.data.sdui.element.SDUITravelerSelectorInputConfig;
import ie.EgdsRoomsTravelerSelector;
import ie.EgdsTravelerSelectorRoom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.nr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITravelerSelectorFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/factory/SDUITravelerSelectorFactoryImpl;", "Lcom/expedia/bookings/data/sdui/factory/SDUITravelerSelectorFactory;", "Lcom/expedia/bookings/data/sdui/factory/SDUIRoomFactory;", "roomFactory", "Lcom/expedia/bookings/data/sdui/factory/SDUIStepInputConfigFactory;", "stepInputConfigFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/factory/SDUIRoomFactory;Lcom/expedia/bookings/data/sdui/factory/SDUIStepInputConfigFactory;)V", "Lie/r;", "egdsRoomsTravelerSelector", "Lcom/expedia/bookings/data/sdui/element/SDUIRoomsTravelerSelector;", "createTravelerSelector", "(Lie/r;)Lcom/expedia/bookings/data/sdui/element/SDUIRoomsTravelerSelector;", "Lcom/expedia/bookings/data/sdui/factory/SDUIRoomFactory;", "Lcom/expedia/bookings/data/sdui/factory/SDUIStepInputConfigFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITravelerSelectorFactoryImpl implements SDUITravelerSelectorFactory {

    @NotNull
    private final SDUIRoomFactory roomFactory;

    @NotNull
    private final SDUIStepInputConfigFactory stepInputConfigFactory;

    /* compiled from: SDUITravelerSelectorFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[nr0.values().length];
            try {
                iArr[nr0.f196550j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[nr0.f196547g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[nr0.f196548h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[nr0.f196549i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[nr0.f196551k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SDUITravelerSelectorFactoryImpl(@NotNull SDUIRoomFactory roomFactory, @NotNull SDUIStepInputConfigFactory stepInputConfigFactory) {
        Intrinsics.checkNotNullParameter(roomFactory, "roomFactory");
        Intrinsics.checkNotNullParameter(stepInputConfigFactory, "stepInputConfigFactory");
        this.roomFactory = roomFactory;
        this.stepInputConfigFactory = stepInputConfigFactory;
    }

    @Override // com.expedia.bookings.data.sdui.factory.SDUITravelerSelectorFactory
    @NotNull
    public SDUIRoomsTravelerSelector createTravelerSelector(@NotNull EgdsRoomsTravelerSelector egdsRoomsTravelerSelector) {
        String str;
        String str2;
        EgdsTravelerSelectorRoom egdsTravelerSelectorRoom;
        Intrinsics.checkNotNullParameter(egdsRoomsTravelerSelector, "egdsRoomsTravelerSelector");
        Integer maxRoomCount = egdsRoomsTravelerSelector.getMaxRoomCount();
        List<EgdsRoomsTravelerSelector.Validation> listM101665h = egdsRoomsTravelerSelector.m101665h();
        List<SDUIStepInputConfig> listM123527n = null;
        if (listM101665h != null) {
            String errorMessage = null;
            String errorMessage2 = null;
            for (EgdsRoomsTravelerSelector.Validation validation : listM101665h) {
                EgdsRoomsTravelerSelector.OnEGDSTravelersInputValidation onEGDSTravelersInputValidation = validation.getOnEGDSTravelersInputValidation();
                nr0 type = onEGDSTravelersInputValidation != null ? onEGDSTravelersInputValidation.getType() : null;
                int i14 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i14 != -1) {
                    if (i14 == 1) {
                        errorMessage = validation.getErrorMessage();
                    } else if (i14 == 2) {
                        errorMessage2 = validation.getErrorMessage();
                    } else if (i14 != 3 && i14 != 4 && i14 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            str = errorMessage;
            str2 = errorMessage2;
        } else {
            str = null;
            str2 = null;
        }
        List<EgdsRoomsTravelerSelector.Room> listM101664g = egdsRoomsTravelerSelector.m101664g();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM101664g, 10));
        Iterator<T> it = listM101664g.iterator();
        while (it.hasNext()) {
            arrayList.add(this.roomFactory.createRoom(((EgdsRoomsTravelerSelector.Room) it.next()).getEgdsTravelerSelectorRoom()));
        }
        EgdsRoomsTravelerSelector.Room room = (EgdsRoomsTravelerSelector.Room) CollectionsKt.firstOrNull(egdsRoomsTravelerSelector.m101664g());
        if (room != null && (egdsTravelerSelectorRoom = room.getEgdsTravelerSelectorRoom()) != null) {
            listM123527n = this.stepInputConfigFactory.createSDUIStepInputConfig(egdsTravelerSelectorRoom);
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new SDUIRoomsTravelerSelector(maxRoomCount != null ? maxRoomCount.intValue() : 8, new SDUITravelerSelectorInputConfig(listM123527n), arrayList, str, str2);
    }
}
