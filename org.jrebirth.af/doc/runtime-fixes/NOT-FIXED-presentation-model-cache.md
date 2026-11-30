# NOT FIXED — presentation slide model retention

Every visited slide model (with its nodes, `WebView`s and tiles rebuilt on demand) stays cached by the facade for the whole session; evicting it needs a core component release contract. `AbstractTemplateView.bindWidth/bindHeight` still use `localFacade().globalFacade()`; replacing them changes protected API. Risk: memory grows with very large presentations.
