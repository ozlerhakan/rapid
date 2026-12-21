import React from 'react';
import {createRoot} from 'react-dom/client';
import HomePage from './components/HomePage';
import 'bootstrap/dist/css/bootstrap.min.css'
import 'react-split-pane/styles.css'
import './custom.css';

createRoot(document.getElementById('root')).render(<HomePage />);
