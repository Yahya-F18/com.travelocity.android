package com.google.android.libraries.places.widget;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.RecentlyNonNull;
import androidx.fragment.app.Fragment;
import androidx.view.C4103j0;
import androidx.view.InterfaceC4106k0;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.google.android.libraries.places.C18815R;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.internal.zzkp;
import com.google.android.libraries.places.internal.zzlc;
import com.google.android.libraries.places.internal.zzld;
import com.google.android.libraries.places.internal.zzle;
import com.google.android.libraries.places.internal.zzlh;
import com.google.android.libraries.places.widget.Autocomplete;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public class AutocompleteSupportFragment extends Fragment {
    private final C4103j0 zza;
    private final C4103j0 zzb;
    private zzld zzc;
    private PlaceSelectionListener zzd;

    public AutocompleteSupportFragment() {
        super(C18815R.layout.places_autocomplete_fragment);
        this.zza = new C4103j0();
        this.zzb = new C4103j0();
        this.zzc = zzle.zzo(AutocompleteActivityMode.OVERLAY, AbstractC55507l0.m172888A(), zzlc.FRAGMENT);
    }

    @RecentlyNonNull
    public static AutocompleteSupportFragment newInstance() {
        return new AutocompleteSupportFragment();
    }

    private final void zze(View view) {
        view.setVisibility(true != TextUtils.isEmpty((CharSequence) this.zza.m18665f()) ? 0 : 8);
    }

    private final void zzf() {
        Intent intentBuild = new Autocomplete.IntentBuilder(this.zzc.zzn()).build(requireContext());
        if (requireView().isEnabled()) {
            requireView().setEnabled(false);
            startActivityForResult(intentBuild, 30421);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zzg(EditText editText, View view, CharSequence charSequence) {
        try {
            editText.setHint(charSequence);
            view.setContentDescription(charSequence);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzc(EditText editText, View view, CharSequence charSequence) {
        try {
            editText.setText(charSequence);
            zze(view);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i14, int i15, Intent intent) {
        if (i14 == 30421) {
            try {
                PlaceSelectionListener placeSelectionListener = this.zzd;
                if (placeSelectionListener == null) {
                    if (Log.isLoggable("Places", 5)) {
                        Log.w("Places", "No PlaceSelectionListener is set. No result will be delivered.");
                    }
                } else if (intent == null) {
                    if (Log.isLoggable("Places", 6)) {
                        Log.e("Places", "Intent data was null.");
                    }
                } else {
                    if (i15 != -1) {
                        placeSelectionListener.onError(Autocomplete.getStatusFromIntent(intent));
                        return;
                    }
                    Place placeFromIntent = Autocomplete.getPlaceFromIntent(intent);
                    placeSelectionListener.onPlaceSelected(placeFromIntent);
                    setText(placeFromIntent.getName());
                }
            } catch (Error | RuntimeException e14) {
                zzkp.zzb(e14);
                throw e14;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            try {
                zzle zzleVar = (zzle) bundle.getParcelable(UrlParamsAndKeys.optionsParam);
                if (zzleVar == null) {
                    return;
                }
                if (this.zza.m18665f() == 0) {
                    this.zza.mo18673n(zzleVar.zzd());
                }
                if (this.zzb.m18665f() == 0) {
                    this.zzb.mo18673n(zzleVar.zze());
                }
                this.zzc = zzleVar.zzn();
            } catch (Error | RuntimeException e14) {
                zzkp.zzb(e14);
                throw e14;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        requireView().setEnabled(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@RecentlyNonNull Bundle bundle) {
        bundle.putParcelable(UrlParamsAndKeys.optionsParam, this.zzc.zzn());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@RecentlyNonNull View view, Bundle bundle) {
        final View viewFindViewById = view.findViewById(C18815R.id.places_autocomplete_search_button);
        final View viewFindViewById2 = view.findViewById(C18815R.id.places_autocomplete_clear_button);
        final EditText editText = (EditText) view.findViewById(C18815R.id.places_autocomplete_search_input);
        editText.setHint(zzlh.zzc(requireContext(), C18815R.string.places_autocomplete_search_hint));
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzi
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                this.zza.zza(view2);
            }
        });
        editText.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zze
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                this.zza.zzb(view2);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzf
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                this.zza.setText(null);
            }
        });
        zze(viewFindViewById2);
        this.zza.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.google.android.libraries.places.widget.zzg
            @Override // androidx.view.InterfaceC4106k0
            public final /* synthetic */ void onChanged(Object obj) {
                this.zza.zzc(editText, viewFindViewById2, (CharSequence) obj);
            }
        });
        this.zzb.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.google.android.libraries.places.widget.zzh
            @Override // androidx.view.InterfaceC4106k0
            public final /* synthetic */ void onChanged(Object obj) {
                AutocompleteSupportFragment.zzg(editText, viewFindViewById, (CharSequence) obj);
            }
        });
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setActivityMode(@RecentlyNonNull AutocompleteActivityMode autocompleteActivityMode) {
        this.zzc.zza(autocompleteActivityMode);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setCountries(@RecentlyNonNull List<String> list) {
        this.zzc.zzh(list);
        return this;
    }

    @RecentlyNonNull
    @Deprecated
    public AutocompleteSupportFragment setCountry(String str) {
        this.zzc.zzo(str);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setHint(CharSequence charSequence) {
        try {
            if (charSequence != null) {
                this.zzc.zze(charSequence.toString());
                this.zzb.mo18673n(charSequence);
                return this;
            }
            String string = getString(C18815R.string.places_autocomplete_search_hint);
            this.zzc.zze(string);
            this.zzb.mo18673n(string);
            return this;
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setLocationBias(LocationBias locationBias) {
        this.zzc.zzf(locationBias);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setLocationRestriction(LocationRestriction locationRestriction) {
        this.zzc.zzg(locationRestriction);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setOnPlaceSelectedListener(PlaceSelectionListener placeSelectionListener) {
        this.zzd = placeSelectionListener;
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setPlaceFields(@RecentlyNonNull List<Place.Field> list) {
        this.zzc.zzb(list);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setRegionCode(String str) {
        this.zzc.zzm(str);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setText(CharSequence charSequence) {
        try {
            this.zzc.zzd(TextUtils.isEmpty(charSequence) ? null : charSequence.toString());
            this.zza.mo18673n(charSequence);
            return this;
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @RecentlyNonNull
    @Deprecated
    public AutocompleteSupportFragment setTypeFilter(TypeFilter typeFilter) {
        this.zzc.zzi(typeFilter);
        return this;
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setTypesFilter(@RecentlyNonNull List<String> list) {
        this.zzc.zzj(list);
        return this;
    }

    public final /* synthetic */ void zza(View view) {
        zzf();
    }

    public final /* synthetic */ void zzb(View view) {
        zzf();
    }

    @RecentlyNonNull
    public AutocompleteSupportFragment setCountries(@RecentlyNonNull String... strArr) {
        this.zzc.zzh(AbstractC55507l0.m172901v(strArr));
        return this;
    }
}
